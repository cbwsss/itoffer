package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.ResumeBasicinfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InnovationService {
    private static final List<String> SKILL_KEYWORDS = Arrays.asList(
            "java", "jsp", "servlet", "spring", "springboot", "mysql", "sql",
            "html", "css", "javascript", "jquery", "vue", "react", "python",
            "linux", "redis", "docker", "git", "maven", "test", "ui", "web");

    private final InnovationDAO innovationDAO = new InnovationDAO();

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
        ResumeBasicinfo resume = innovationDAO.selectResumeByApplicantId(applicantId);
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
        List<Job> jobs = innovationDAO.selectOpenJobs();
        List<JobInsight> insights = new ArrayList<JobInsight>();
        for (Job job : jobs) {
            insights.add(analyzeJob(job));
        }
        Collections.sort(insights, new Comparator<JobInsight>() {
            public int compare(JobInsight left, JobInsight right) {
                return right.getHeatScore() - left.getHeatScore();
            }
        });
        return limit(insights, limit);
    }

    public SkillGapReport analyzeSkillGap(int applicantId) {
        ResumeBasicinfo resume = innovationDAO.selectResumeByApplicantId(applicantId);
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
        List<Job> jobs = innovationDAO.selectOpenJobs();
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
        return limit(insights, limit);
    }

    public DashboardStats dashboardStats() {
        DashboardStats stats = innovationDAO.selectDashboardStats();
        int excellent = 0;
        int good = 0;
        int normal = 0;
        int weak = 0;
        for (ResumeBasicinfo resume : innovationDAO.selectAllResumes()) {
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

    public ResumeCompleteness resumeCompletenessByApplicantId(int applicantId) {
        return evaluateResumeCompleteness(innovationDAO.selectResumeByApplicantId(applicantId));
    }

    public ResumeCompleteness resumeCompletenessByResumeId(int resumeId) {
        return evaluateResumeCompleteness(innovationDAO.selectResumeById(resumeId));
    }

    public MatchResult matchByApplicantAndJob(int applicantId, int jobId) {
        return match(innovationDAO.selectResumeByApplicantId(applicantId), innovationDAO.selectJobById(jobId));
    }

    private int parseMonthlySalary(String salary) {
        if (isBlank(salary)) {
            return 0;
        }
        String text = salary.replace(",", "").toLowerCase();
        Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)?)").matcher(text);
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
            average = average * 10000 / 12;
        } else if (text.contains("万")) {
            average = average * 10000;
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
