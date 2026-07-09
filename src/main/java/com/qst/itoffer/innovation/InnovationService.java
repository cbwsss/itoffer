package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.bean.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InnovationService {
    private static final List<String> SKILL_KEYWORDS = Arrays.asList(
            "java", "jsp", "servlet", "spring", "springboot", "mysql", "sql",
            "html", "css", "javascript", "jquery", "vue", "react", "python",
            "linux", "redis", "docker", "git", "maven", "test", "ui", "web",
            "前端", "后端", "开发", "测试", "数据", "分析", "ai", "标注",
            "产品", "运营", "设计", "支持", "教师", "银行", "科技", "管培生",
            "自动化", "实施");
    private static final Pattern SALARY_NUMBER_PATTERN = Pattern.compile("(\\d+(?:\\.\\d+)?)");
    private static final double TEN_THOUSAND = 10000.0d;
    private static final double MONTHS_PER_YEAR = 12.0d;

    private final InnovationDAO innovationDAO = new InnovationDAO();
    private final Object cacheLock = new Object();
    private DashboardStats dashboardStatsCache;
    private long dashboardStatsExpiresAt;
    private List<JobInsight> jobInsightsCache;
    private long jobInsightsExpiresAt;
    private List<SalaryInsight> salaryInsightsCache;
    private long salaryInsightsExpiresAt;

    private enum CacheType {
        JOB_INSIGHTS,
        SALARY_INSIGHTS
    }

    public ResumeCompleteness evaluateResumeCompleteness(ResumeBasicinfo resume) {
        ResumeCompleteness completeness = new ResumeCompleteness();
        if (resume == null) {
            completeness.setScore(0);
            completeness.setLevel("empty");
            completeness.getMissingItems().add("resume");
            completeness.getSuggestions().add("Create a resume before applying for jobs.");
            return completeness;
        }

        int score = 0;
        score += addIfPresent(completeness, resume.getRealName(), 10, "真实姓名");
        score += addIfPresent(completeness, resume.getGender(), 5, "性别");
        score += resume.getBirthday() == null ? missing(completeness, "出生日期") : 5;
        score += addIfPresent(completeness, resume.getCurrentLoc(), 10, "当前所在地");
        score += addIfPresent(completeness, resume.getResidentLoc(), 5, "户籍所在地");
        score += addIfPresent(completeness, resume.getTelephone(), 10, "联系电话");
        score += addIfPresent(completeness, resume.getEmail(), 10, "邮箱");
        score += addIfPresent(completeness, resume.getJobIntension(), 20, "求职意向");
        score += addIfPresent(completeness, resume.getJobExperience(), 20, "工作经历");
        score += addIfPresent(completeness, resume.getHeadShot(), 5, "头像");

        completeness.setScore(Math.min(score, 100));
        if (score >= 85) {
            completeness.setLevel("优秀");
        } else if (score >= 70) {
            completeness.setLevel("良好");
        } else if (score >= 50) {
            completeness.setLevel("一般");
        } else {
            completeness.setLevel("较弱");
        }

        if (!completeness.getMissingItems().isEmpty()) {
            completeness.getSuggestions().add("请完善缺失的简历信息，提升岗位匹配准确度。");
        }
        if (isBlank(resume.getJobExperience())) {
            completeness.getSuggestions().add("建议补充项目经历或工作经历，并写清楚使用过的技术。");
        }
        return completeness;
    }

    public MatchResult match(ResumeBasicinfo resume, Job job) {
        MatchResult result = new MatchResult();
        result.setJob(job);
        if (resume == null || job == null) {
            result.setScore(0);
            result.getSuggestions().add("简历或岗位数据缺失，暂时无法计算匹配度。");
            return result;
        }

        int score = 0;
        String intention = normalize(resume.getJobIntension());
        String experience = normalize(resume.getJobExperience());
        String currentLoc = normalize(resume.getCurrentLoc());
        String jobName = normalize(job.getJobName());
        String jobDesc = normalize(job.getJobDesc());
        String jobArea = normalize(job.getJobArea());

        int intentionScore = keywordOverlap(intention, jobName + " " + jobDesc, 35);
        score += intentionScore;
        if (intentionScore >= 20) {
            result.getReasons().add("求职意向与岗位方向接近");
        } else {
            result.getSuggestions().add("建议把求职意向写得更接近目标岗位名称");
        }

        int skillScore = keywordOverlap(experience, jobName + " " + jobDesc, 30);
        score += skillScore;
        if (skillScore >= 15) {
            result.getReasons().add("简历经历包含相关技术关键词");
        } else {
            result.getSuggestions().add("建议补充相关技术关键词和项目经历");
        }

        if (!isBlank(currentLoc) && !isBlank(jobArea) && (currentLoc.contains(jobArea) || jobArea.contains(currentLoc))) {
            score += 20;
            result.getReasons().add("当前所在地与工作地区匹配");
        } else if (!isBlank(jobArea)) {
            result.getSuggestions().add("当前所在地与工作地区匹配度不高");
        }

        ResumeCompleteness completeness = evaluateResumeCompleteness(resume);
        int completenessScore = completeness.getScore() / 10;
        score += completenessScore;
        if (completeness.getScore() >= 80) {
            result.getReasons().add("简历完整度较高");
        }

        if (job.getApplyNum() <= 5) {
            score += 5;
            result.getReasons().add("投递人数较少，竞争压力较低");
        }

        result.setScore(Math.min(score, 100));
        return result;
    }

    public List<MatchResult> recommendJobs(int applicantId, int limit) {
        ResumeBasicinfo resume = innovationDAO.selectResumeByApplicantId(applicantId).orElse(null);
        List<Job> jobs = innovationDAO.selectOpenJobs();
        List<MatchResult> results = new ArrayList<MatchResult>();
        for (Job job : jobs) {
            results.add(match(resume, job));
        }
        Collections.sort(results, new Comparator<MatchResult>() {
            public int compare(MatchResult left, MatchResult right) {
                return right.getScore() - left.getScore();
            }
        });
        return limit(results, limit);
    }

    public List<ApplicationRanking> rankApplications(Integer companyId, Integer jobId, int limit) {
        List<ApplicationRanking> rankings = innovationDAO.selectApplicationsForRanking(companyId, jobId);
        for (ApplicationRanking ranking : rankings) {
            ranking.setMatch(match(ranking.getResume(), ranking.getJob()));
        }
        Collections.sort(rankings, new Comparator<ApplicationRanking>() {
            public int compare(ApplicationRanking left, ApplicationRanking right) {
                return right.getMatch().getScore() - left.getMatch().getScore();
            }
        });
        return limit(rankings, limit);
    }

    public List<JobInsight> analyzeJobInsights(int limit) {
        return limit(loadJobInsights(0), limit);
    }

    private List<JobInsight> buildJobInsights() {
        return buildJobInsights(null);
    }

    private List<JobInsight> buildJobInsights(Integer companyId) {
        List<Job> jobs = innovationDAO.selectOpenJobs(companyId);
        List<JobInsight> insights = new ArrayList<JobInsight>();
        for (Job job : jobs) {
            insights.add(analyzeJob(job));
        }
        Collections.sort(insights, new Comparator<JobInsight>() {
            public int compare(JobInsight left, JobInsight right) {
                return right.getHeatScore() - left.getHeatScore();
            }
        });
        return insights;
    }

    public SkillGapReport analyzeSkillGap(int applicantId) {
        ResumeBasicinfo resume = innovationDAO.selectResumeByApplicantId(applicantId).orElse(null);
        List<Job> jobs = innovationDAO.selectOpenJobs();
        SkillGapReport report = new SkillGapReport();
        if (resume == null) {
            report.setTargetDirection("未填写求职意向");
            report.getSuggestions().add("请先完善简历，系统才能分析技能差距。");
            return report;
        }

        report.setTargetDirection(isBlank(resume.getJobIntension()) ? "未填写求职意向" : resume.getJobIntension());
        Set<String> ownedSkills = keywords(resume.getJobIntension() + " " + resume.getJobExperience());
        Set<String> requiredSkills = new HashSet<String>();
        for (Job job : jobs) {
            requiredSkills.addAll(keywords(job.getJobName() + " " + job.getJobDesc()));
        }

        for (String skill : SKILL_KEYWORDS) {
            if (ownedSkills.contains(skill)) {
                report.getOwnedSkills().add(skill);
            } else if (requiredSkills.contains(skill)) {
                report.getMissingSkills().add(skill);
            }
        }

        int requiredCount = report.getOwnedSkills().size() + report.getMissingSkills().size();
        int readiness = requiredCount == 0 ? 0 : report.getOwnedSkills().size() * 100 / requiredCount;
        report.setReadinessScore(readiness);

        if (report.getMissingSkills().isEmpty()) {
            report.getSuggestions().add("当前简历技能覆盖较好，可以继续补充项目成果和职责描述。");
        } else {
            report.getSuggestions().add("建议优先补充缺失技能对应的学习经历或项目经历。");
            report.getSuggestions().add("投递前可把掌握的技术写进工作经历，提高系统匹配分。");
        }
        return report;
    }

    public List<SalaryInsight> analyzeSalaryInsights(int limit) {
        return limit(loadSalaryInsights(0), limit);
    }

    private List<SalaryInsight> buildSalaryInsights() {
        return buildSalaryInsights(null);
    }

    private List<SalaryInsight> buildSalaryInsights(Integer companyId) {
        List<Job> jobs = innovationDAO.selectOpenJobs(companyId);
        List<SalaryInsight> insights = new ArrayList<SalaryInsight>();
        for (Job job : jobs) {
            SalaryInsight insight = new SalaryInsight();
            insight.setJob(job);
            int monthlySalary = parseMonthlySalary(job.getJobSalary());
            insight.setMonthlySalary(monthlySalary);
            if (monthlySalary >= 8000) {
                insight.setSalaryLevel("较高");
                insight.setSuggestion("薪资竞争力较强，适合重点关注。");
            } else if (monthlySalary >= 5000) {
                insight.setSalaryLevel("中等");
                insight.setSuggestion("薪资处于中等水平，可结合岗位成长空间判断。");
            } else if (monthlySalary > 0) {
                insight.setSalaryLevel("入门");
                insight.setSuggestion("薪资偏入门，更适合看重培训和经验积累的求职者。");
            } else {
                insight.setSalaryLevel("未知");
                insight.setSuggestion("薪资格式不明确，建议查看岗位详情或联系企业确认。");
            }
            insights.add(insight);
        }
        Collections.sort(insights, new Comparator<SalaryInsight>() {
            public int compare(SalaryInsight left, SalaryInsight right) {
                return right.getMonthlySalary() - left.getMonthlySalary();
            }
        });
        return insights;
    }

    public DashboardStats dashboardStats() {
        return loadDashboardStats(0);
    }

    private DashboardStats buildDashboardStats() {
        return buildDashboardStats(null);
    }

    private DashboardStats buildDashboardStats(Integer companyId) {
        DashboardStats stats = innovationDAO.selectDashboardStats(companyId);
        int excellent = 0;
        int good = 0;
        int normal = 0;
        int weak = 0;
        for (ResumeBasicinfo resume : innovationDAO.selectAllResumes(companyId)) {
            String level = evaluateResumeCompleteness(resume).getLevel();
            if ("优秀".equals(level)) {
                excellent++;
            } else if ("良好".equals(level)) {
                good++;
            } else if ("一般".equals(level)) {
                normal++;
            } else {
                weak++;
            }
        }
        stats.getResumeCompletenessDistribution().add(new TopItem("优秀", excellent));
        stats.getResumeCompletenessDistribution().add(new TopItem("良好", good));
        stats.getResumeCompletenessDistribution().add(new TopItem("一般", normal));
        stats.getResumeCompletenessDistribution().add(new TopItem("较弱", weak));
        return stats;
    }

    public AdminInsightReport adminInsightReport(int limit, int cacheSeconds) {
        return adminInsightReport(null, limit, cacheSeconds);
    }

    public AdminInsightReport adminInsightReport(User user, int limit, int cacheSeconds) {
        int boundedLimit = limit <= 0 ? 8 : Math.min(limit, 30);
        int boundedCacheSeconds = Math.max(0, Math.min(cacheSeconds, 300));
        OptionalInt scopedCompanyId = scopedCompanyId(user);
        Integer companyId = scopedCompanyId.isPresent() ? Integer.valueOf(scopedCompanyId.getAsInt()) : null;
        DashboardStats stats = loadDashboardStats(boundedCacheSeconds, companyId);
        List<JobInsight> jobInsights = loadJobInsights(boundedCacheSeconds, companyId);
        List<SalaryInsight> salaryInsights = loadSalaryInsights(boundedCacheSeconds, companyId);
        List<ApplicationRanking> topCandidates = rankApplications(companyId, null, boundedLimit);

        AdminInsightReport report = new AdminInsightReport();
        report.setStats(stats);
        report.setRoleCode(user == null ? 0 : user.getUserRole());
        report.setHotJobs(limit(jobInsights, boundedLimit));
        report.setHighSalaryJobs(limit(salaryInsights, boundedLimit));
        if (user != null && user.getUserRole() == 2) {
            report.setTopCandidates(topCandidates);
        }
        report.setGeneratedAt(System.currentTimeMillis());
        report.setCacheSeconds(boundedCacheSeconds);
        report.setRoleName(roleName(user));
        report.setScopeName(companyId == null ? "全平台数据" : "绑定企业：" + companyId);
        customizeReport(report, user, stats, jobInsights, salaryInsights, topCandidates);
        return report;
    }

    public ResumeCompleteness resumeCompletenessByApplicantId(int applicantId) {
        return evaluateResumeCompleteness(innovationDAO.selectResumeByApplicantId(applicantId).orElse(null));
    }

    public ResumeCompleteness resumeCompletenessByResumeId(int resumeId) {
        return evaluateResumeCompleteness(innovationDAO.selectResumeById(resumeId).orElse(null));
    }

    public MatchResult matchByApplicantAndJob(int applicantId, int jobId) {
        return match(innovationDAO.selectResumeByApplicantId(applicantId).orElse(null),
                innovationDAO.selectJobById(jobId).orElse(null));
    }

    private DashboardStats loadDashboardStats(int cacheSeconds) {
        return loadDashboardStats(cacheSeconds, null);
    }

    private DashboardStats loadDashboardStats(int cacheSeconds, Integer companyId) {
        long now = System.currentTimeMillis();
        if (cacheSeconds <= 0 || companyId != null) {
            return buildDashboardStats(companyId);
        }
        synchronized (cacheLock) {
            if (dashboardStatsCache == null || dashboardStatsExpiresAt <= now) {
                dashboardStatsCache = buildDashboardStats(null);
                dashboardStatsExpiresAt = now + cacheSeconds * 1000L;
            }
            return dashboardStatsCache;
        }
    }

    private List<JobInsight> loadJobInsights(int cacheSeconds) {
        return loadJobInsights(cacheSeconds, null);
    }

    private List<JobInsight> loadJobInsights(int cacheSeconds, final Integer companyId) {
        if (companyId != null) {
            return buildJobInsights(companyId);
        }
        return loadCachedList(cacheSeconds, CacheType.JOB_INSIGHTS, new Supplier<List<JobInsight>>() {
            public List<JobInsight> get() {
                return buildJobInsights(null);
            }
        });
    }

    private List<SalaryInsight> loadSalaryInsights(int cacheSeconds) {
        return loadSalaryInsights(cacheSeconds, null);
    }

    private List<SalaryInsight> loadSalaryInsights(int cacheSeconds, final Integer companyId) {
        if (companyId != null) {
            return buildSalaryInsights(companyId);
        }
        return loadCachedList(cacheSeconds, CacheType.SALARY_INSIGHTS, new Supplier<List<SalaryInsight>>() {
            public List<SalaryInsight> get() {
                return buildSalaryInsights(null);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> loadCachedList(int cacheSeconds, CacheType cacheType, Supplier<List<T>> supplier) {
        long now = System.currentTimeMillis();
        if (cacheSeconds <= 0) {
            return supplier.get();
        }
        synchronized (cacheLock) {
            if (cacheType == CacheType.JOB_INSIGHTS) {
                if (jobInsightsCache == null || jobInsightsExpiresAt <= now) {
                    jobInsightsCache = (List<JobInsight>) supplier.get();
                    jobInsightsExpiresAt = now + cacheSeconds * 1000L;
                }
                return (List<T>) jobInsightsCache;
            }
            if (salaryInsightsCache == null || salaryInsightsExpiresAt <= now) {
                salaryInsightsCache = (List<SalaryInsight>) supplier.get();
                salaryInsightsExpiresAt = now + cacheSeconds * 1000L;
            }
            return (List<T>) salaryInsightsCache;
        }
    }

    private int countLowCompleteness(DashboardStats stats) {
        int count = 0;
        for (TopItem item : stats.getResumeCompletenessDistribution()) {
            if (item.getName() != null && (item.getName().contains("弱") || item.getName().contains("一般")
                    || item.getName().contains("杈") || item.getName().contains("涓"))) {
                count += item.getValue();
            }
        }
        return count;
    }

    private int countHotJobs(List<JobInsight> insights) {
        int count = 0;
        for (JobInsight insight : insights) {
            if (insight.getHeatScore() >= 70) {
                count++;
            }
        }
        return count;
    }

    private int countHighSalaryJobs(List<SalaryInsight> insights) {
        int count = 0;
        for (SalaryInsight insight : insights) {
            if (insight.getMonthlySalary() >= 8000) {
                count++;
            }
        }
        return count;
    }

    private void customizeReport(AdminInsightReport report, User user, DashboardStats stats,
                                 List<JobInsight> jobInsights, List<SalaryInsight> salaryInsights,
                                 List<ApplicationRanking> topCandidates) {
        int role = user == null ? 0 : user.getUserRole();
        if (role == 3) {
            report.getAlerts().add(new TopItem("platformJobs", stats.getJobCount()));
            report.getAlerts().add(new TopItem("platformCompanies", stats.getCompanyCount()));
            report.getAlerts().add(new TopItem("platformApplications", stats.getApplicationCount()));
            report.getAlerts().add(new TopItem("hotJobs", countHotJobs(jobInsights)));
            report.setFocusItems(limit(stats.getTopAreas(), 8));
            report.getQuickActions().add(new ActionItem("用户与权限", "维护后台用户角色和企业绑定范围", "userList.jsp"));
            report.getQuickActions().add(new ActionItem("平台企业库", "查看和维护平台企业数据", "../CompanyServlet?type=list"));
            report.getQuickActions().add(new ActionItem("系统参数", "检查平台默认审核和运行参数", "systemParams.jsp"));
        } else if (role == 2) {
            report.getAlerts().add(new TopItem("pendingApplications", countApplications(topCandidates, 1)));
            report.getAlerts().add(new TopItem("reviewedApplications", countApplications(topCandidates, 2)));
            report.getAlerts().add(new TopItem("notifiedApplications", countApplications(topCandidates, 3)));
            report.getAlerts().add(new TopItem("highMatchCandidates", countHighMatchCandidates(topCandidates)));
            report.setFocusItems(topCandidateItems(topCandidates, 8));
            report.getQuickActions().add(new ActionItem("处理投递", "审核本企业候选人并发送面试通知", "jobApplyList.jsp"));
            report.getQuickActions().add(new ActionItem("维护职位", "调整本企业招聘岗位和招聘状态", "../JobServlet?type=list"));
            report.getQuickActions().add(new ActionItem("企业资料", "更新企业介绍、图片和招聘状态", "../CompanyServlet?type=list"));
        } else {
            int weakResumeCount = countLowCompleteness(stats);
            report.getAlerts().add(new TopItem("lowCompletenessResumes", weakResumeCount));
            report.getAlerts().add(new TopItem("allResumes", stats.getResumeCount()));
            report.getAlerts().add(new TopItem("platformApplications", stats.getApplicationCount()));
            report.getAlerts().add(new TopItem("hotJobs", countHotJobs(jobInsights)));
            report.setFocusItems(limit(stats.getResumeCompletenessDistribution(), 8));
            report.getQuickActions().add(new ActionItem("简历查询", "查看简历状态并跟进资料完善", "../ResumeServlet?type=list"));
            report.getQuickActions().add(new ActionItem("热门岗位", "根据平台热门岗位引导求职者完善意向", "adminInsight.jsp"));
            report.getQuickActions().add(new ActionItem("密码修改", "维护当前后台账号安全", "passwordUpdate.jsp"));
        }
    }

    private int countApplications(List<ApplicationRanking> rankings, int state) {
        int count = 0;
        for (ApplicationRanking ranking : rankings) {
            if (ranking.getApplication() != null && ranking.getApplication().getApplyState() == state) {
                count++;
            }
        }
        return count;
    }

    private int countHighMatchCandidates(List<ApplicationRanking> rankings) {
        int count = 0;
        for (ApplicationRanking ranking : rankings) {
            if (ranking.getMatch() != null && ranking.getMatch().getScore() >= 60) {
                count++;
            }
        }
        return count;
    }

    private List<TopItem> topCandidateItems(List<ApplicationRanking> rankings, int limit) {
        List<TopItem> items = new ArrayList<TopItem>();
        for (ApplicationRanking ranking : rankings) {
            if (ranking.getResume() != null && ranking.getMatch() != null) {
                items.add(new TopItem(ranking.getResume().getRealName(), ranking.getMatch().getScore()));
            }
        }
        return limit(items, limit);
    }

    private OptionalInt scopedCompanyId(User user) {
        if (user != null && user.getUserRole() == 2 && user.getUserCompanyId() > 0) {
            return OptionalInt.of(user.getUserCompanyId());
        }
        return OptionalInt.empty();
    }

    private String roleName(User user) {
        if (user == null) {
            return "未登录";
        }
        if (user.getUserRole() == 3) {
            return "系统管理员";
        }
        if (user.getUserRole() == 2) {
            return "企业管理员";
        }
        return "运营用户";
    }

    private int parseMonthlySalary(String salary) {
        if (isBlank(salary)) {
            return 0;
        }
        String text = salary.replace(",", "").toLowerCase();
        Matcher matcher = SALARY_NUMBER_PATTERN.matcher(text);
        List<Double> numbers = new ArrayList<Double>();
        while (matcher.find()) {
            numbers.add(Double.valueOf(matcher.group(1)));
        }
        if (numbers.isEmpty()) {
            return 0;
        }

        double total = 0;
        for (Double number : numbers) {
            total += number.doubleValue();
        }
        double average = total / numbers.size();
        if (text.contains("万") && text.contains("年")) {
            average = average * TEN_THOUSAND / MONTHS_PER_YEAR;
        } else if (text.contains("万")) {
            average = average * TEN_THOUSAND;
        }
        return (int) Math.round(average);
    }

    private JobInsight analyzeJob(Job job) {
        JobInsight insight = new JobInsight();
        insight.setJob(job);

        int applyNum = Math.max(job.getApplyNum(), 0);
        int hiringNum = Math.max(job.getJobHiringnum(), 1);
        int heat = Math.min(70, applyNum * 8) + Math.min(20, hiringNum * 2);

        Date endDate = job.getJobEnddate();
        if (endDate != null) {
            long daysLeft = (endDate.getTime() - System.currentTimeMillis()) / (1000L * 60L * 60L * 24L);
            if (daysLeft >= 0 && daysLeft <= 7) {
                insight.getTags().add("即将截止");
                heat += 10;
            }
        }

        if (applyNum >= hiringNum * 5) {
            insight.setCompetitionLevel("高");
            insight.getTags().add("竞争激烈");
        } else if (applyNum >= hiringNum * 2) {
            insight.setCompetitionLevel("中");
        } else {
            insight.setCompetitionLevel("低");
            insight.getTags().add("推荐投递");
        }

        if (heat >= 70) {
            insight.getTags().add("热门岗位");
        }
        insight.setHeatScore(Math.min(heat, 100));
        return insight;
    }

    private int keywordOverlap(String left, String right, int maxScore) {
        if (isBlank(left) || isBlank(right)) {
            return 0;
        }
        Set<String> leftWords = keywords(left);
        Set<String> rightWords = keywords(right);
        if (leftWords.isEmpty() || rightWords.isEmpty()) {
            return 0;
        }

        int hit = 0;
        for (String word : leftWords) {
            if (rightWords.contains(word)) {
                hit++;
            }
        }
        return Math.min(maxScore, hit * Math.max(8, maxScore / 4));
    }

    private Set<String> keywords(String value) {
        Set<String> keywords = new HashSet<String>();
        String text = normalize(value);
        for (String skill : SKILL_KEYWORDS) {
            if (text.contains(skill)) {
                keywords.add(skill);
            }
        }
        String[] parts = text.split("[^a-z0-9]+");
        for (String part : parts) {
            if (part.length() >= 2) {
                keywords.add(part);
            }
        }
        return keywords;
    }

    private int addIfPresent(ResumeCompleteness completeness, String value, int score, String fieldName) {
        if (isBlank(value)) {
            return missing(completeness, fieldName);
        }
        return score;
    }

    private int missing(ResumeCompleteness completeness, String fieldName) {
        completeness.getMissingItems().add(fieldName);
        return 0;
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private <T> List<T> limit(List<T> list, int limit) {
        if (limit <= 0 || list.size() <= limit) {
            return list;
        }
        return new ArrayList<T>(list.subList(0, limit));
    }
}
