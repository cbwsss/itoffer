package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.JobApply;
import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InnovationDAO {

    public List<Job> selectOpenJobs() {
        return selectOpenJobs(null);
    }

    public List<Job> selectOpenJobs(Integer companyId) {
        List<Job> jobs = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return jobs;
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT j.*, c.company_name, c.company_area, c.company_viewnum, "
                    + "(SELECT COUNT(*) FROM tb_jobapply a WHERE a.job_id = j.job_id) apply_num "
                    + "FROM tb_job j "
                    + "INNER JOIN tb_company c ON j.company_id = c.company_id "
                    + "WHERE j.job_state = 1 "
                    + (companyId != null && companyId.intValue() > 0 ? "AND j.company_id = ? " : "")
                    + "ORDER BY j.job_endtime DESC";
            pstmt = conn.prepareStatement(sql);
            if (companyId != null && companyId.intValue() > 0) {
                pstmt.setInt(1, companyId.intValue());
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                jobs.add(readJob(rs));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return jobs;
    }

    public Optional<ResumeBasicinfo> selectResumeByApplicantId(int applicantId) {
        ResumeBasicinfo resume = null;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return Optional.empty();
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM tb_resume_basicinfo WHERE applicant_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, applicantId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                resume = readResume(rs);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.ofNullable(resume);
    }

    public Optional<ResumeBasicinfo> selectResumeById(int resumeId) {
        ResumeBasicinfo resume = null;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return Optional.empty();
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM tb_resume_basicinfo WHERE basicinfo_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, resumeId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                resume = readResume(rs);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.ofNullable(resume);
    }

    public Optional<Job> selectJobById(int jobId) {
        Job job = null;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return Optional.empty();
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT j.*, c.company_name, c.company_area, c.company_viewnum, "
                    + "(SELECT COUNT(*) FROM tb_jobapply a WHERE a.job_id = j.job_id) apply_num "
                    + "FROM tb_job j "
                    + "INNER JOIN tb_company c ON j.company_id = c.company_id "
                    + "WHERE j.job_id = ? ";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, jobId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                job = readJob(rs);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.ofNullable(job);
    }

    public List<ApplicationRanking> selectApplicationsForRanking(Integer companyId, Integer jobId) {
        List<ApplicationRanking> rankings = new ArrayList<ApplicationRanking>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return rankings;
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT a.apply_id, a.apply_state, a.apply_date, a.applicant_id, ");
            sql.append("j.*, c.company_name, c.company_area, c.company_viewnum, ");
            sql.append("r.basicinfo_id, r.realname, r.gender, r.birthday, r.current_loc, ");
            sql.append("r.resident_loc, r.telephone, r.email, r.job_intension, ");
            sql.append("r.job_experience, r.head_shot, r.resume_state, ");
            sql.append("(SELECT COUNT(*) FROM tb_jobapply x WHERE x.job_id = j.job_id) apply_num ");
            sql.append("FROM tb_jobapply a ");
            sql.append("INNER JOIN tb_job j ON a.job_id = j.job_id ");
            sql.append("INNER JOIN tb_company c ON j.company_id = c.company_id ");
            sql.append("INNER JOIN tb_resume_basicinfo r ON a.applicant_id = r.applicant_id ");
            sql.append("WHERE 1 = 1 ");
            if (companyId != null && companyId.intValue() > 0) {
                sql.append("AND j.company_id = ? ");
            }
            if (jobId != null && jobId.intValue() > 0) {
                sql.append("AND j.job_id = ? ");
            }
            sql.append("ORDER BY a.apply_date DESC");

            pstmt = conn.prepareStatement(sql.toString());
            int index = 1;
            if (companyId != null && companyId.intValue() > 0) {
                pstmt.setInt(index++, companyId.intValue());
            }
            if (jobId != null && jobId.intValue() > 0) {
                pstmt.setInt(index, jobId.intValue());
            }

            rs = pstmt.executeQuery();
            while (rs.next()) {
                JobApply application = new JobApply();
                application.setApplyId(rs.getInt("apply_id"));
                application.setApplyState(rs.getInt("apply_state"));
                application.setApplyDate(rs.getTimestamp("apply_date"));
                application.setApplicantId(rs.getInt("applicant_id"));
                application.setJobId(rs.getInt("job_id"));

                ApplicationRanking ranking = new ApplicationRanking();
                ranking.setApplication(application);
                ranking.setJob(readJob(rs));
                ranking.setResume(readResume(rs));
                rankings.add(ranking);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return rankings;
    }

    public DashboardStats selectDashboardStats() {
        return selectDashboardStats(null);
    }

    public DashboardStats selectDashboardStats(Integer companyId) {
        DashboardStats stats = new DashboardStats();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return stats;
        }

        try {
            if (companyId != null && companyId.intValue() > 0) {
                stats.setJobCount(countByCompany(conn, "SELECT COUNT(*) FROM tb_job WHERE company_id = ?", companyId));
                stats.setResumeCount(countByCompany(conn,
                        "SELECT COUNT(DISTINCT applicant_id) FROM tb_jobapply a "
                                + "INNER JOIN tb_job j ON a.job_id = j.job_id WHERE j.company_id = ?",
                        companyId));
                stats.setApplicationCount(countByCompany(conn,
                        "SELECT COUNT(*) FROM tb_jobapply a INNER JOIN tb_job j ON a.job_id = j.job_id WHERE j.company_id = ?",
                        companyId));
                stats.setCompanyCount(1);
                stats.setTopJobs(topItems(conn,
                        "SELECT j.job_name name, COUNT(a.apply_id) value "
                                + "FROM tb_job j LEFT JOIN tb_jobapply a ON j.job_id = a.job_id "
                                + "WHERE j.company_id = ? GROUP BY j.job_id, j.job_name ORDER BY value DESC LIMIT 8",
                        companyId));
                stats.setTopAreas(topItems(conn,
                        "SELECT IFNULL(NULLIF(job_area, ''), 'unknown') name, COUNT(*) value "
                                + "FROM tb_job WHERE company_id = ? GROUP BY job_area ORDER BY value DESC LIMIT 8",
                        companyId));
            } else {
                stats.setJobCount(count(conn, "tb_job"));
                stats.setResumeCount(count(conn, "tb_resume_basicinfo"));
                stats.setApplicationCount(count(conn, "tb_jobapply"));
                stats.setCompanyCount(count(conn, "tb_company"));
                stats.setTopJobs(topItems(conn,
                        "SELECT j.job_name name, COUNT(a.apply_id) value "
                                + "FROM tb_job j LEFT JOIN tb_jobapply a ON j.job_id = a.job_id "
                                + "GROUP BY j.job_id, j.job_name ORDER BY value DESC LIMIT 8"));
                stats.setTopAreas(topItems(conn,
                        "SELECT IFNULL(NULLIF(job_area, ''), 'unknown') name, COUNT(*) value "
                                + "FROM tb_job GROUP BY job_area ORDER BY value DESC LIMIT 8"));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, null, conn);
        }
        return stats;
    }

    public List<ResumeBasicinfo> selectAllResumes() {
        return selectAllResumes(null);
    }

    public List<ResumeBasicinfo> selectAllResumes(Integer companyId) {
        List<ResumeBasicinfo> resumes = new ArrayList<ResumeBasicinfo>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return resumes;
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM tb_resume_basicinfo";
            if (companyId != null && companyId.intValue() > 0) {
                sql = "SELECT DISTINCT r.* FROM tb_resume_basicinfo r "
                        + "INNER JOIN tb_jobapply a ON r.applicant_id = a.applicant_id "
                        + "INNER JOIN tb_job j ON a.job_id = j.job_id "
                        + "WHERE j.company_id = ?";
            }
            pstmt = conn.prepareStatement(sql);
            if (companyId != null && companyId.intValue() > 0) {
                pstmt.setInt(1, companyId.intValue());
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                resumes.add(readResume(rs));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return resumes;
    }

    private int count(Connection conn, String tableName) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conn.prepareStatement("SELECT COUNT(*) FROM " + tableName);
            rs = pstmt.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBUtil.closeJDBC(rs, pstmt, null);
        }
    }

    private int countByCompany(Connection conn, String sql, Integer companyId) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, companyId.intValue());
            rs = pstmt.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBUtil.closeJDBC(rs, pstmt, null);
        }
    }

    private List<TopItem> topItems(Connection conn, String sql) throws SQLException {
        return topItems(conn, sql, null);
    }

    private List<TopItem> topItems(Connection conn, String sql, Integer companyId) throws SQLException {
        List<TopItem> items = new ArrayList<TopItem>();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conn.prepareStatement(sql);
            if (companyId != null && companyId.intValue() > 0) {
                pstmt.setInt(1, companyId.intValue());
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(new TopItem(rs.getString("name"), rs.getInt("value")));
            }
        } finally {
            DBUtil.closeJDBC(rs, pstmt, null);
        }
        return items;
    }

    private Job readJob(ResultSet rs) throws SQLException {
        Job job = new Job();
        job.setJobId(rs.getInt("job_id"));
        job.setJobName(rs.getString("job_name"));
        job.setJobHiringnum(rs.getInt("job_hiringnum"));
        job.setJobSalary(rs.getString("job_salary"));
        job.setJobArea(rs.getString("job_area"));
        job.setJobDesc(rs.getString("job_desc"));
        job.setJobEnddate(rs.getTimestamp("job_endtime"));
        job.setJobState(rs.getInt("job_state"));
        job.setApplyNum(rs.getInt("apply_num"));

        Company company = new Company();
        company.setCompanyId(rs.getInt("company_id"));
        company.setCompanyName(rs.getString("company_name"));
        company.setCompanyArea(rs.getString("company_area"));
        company.setCompanyViewnum(rs.getInt("company_viewnum"));
        job.setCompany(company);
        return job;
    }

    private ResumeBasicinfo readResume(ResultSet rs) throws SQLException {
        ResumeBasicinfo resume = new ResumeBasicinfo();
        resume.setBasicinfoId(rs.getInt("basicinfo_id"));
        resume.setRealName(rs.getString("realname"));
        resume.setGender(rs.getString("gender"));
        resume.setBirthday(rs.getDate("birthday"));
        resume.setCurrentLoc(rs.getString("current_loc"));
        resume.setResidentLoc(rs.getString("resident_loc"));
        resume.setTelephone(rs.getString("telephone"));
        resume.setEmail(rs.getString("email"));
        resume.setJobIntension(rs.getString("job_intension"));
        resume.setJobExperience(rs.getString("job_experience"));
        resume.setHeadShot(rs.getString("head_shot"));
        resume.setResumeState(rs.getInt("resume_state"));
        return resume;
    }
}
