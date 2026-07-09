package com.qst.itoffer.dao;

import com.qst.itoffer.bean.Applicant;
import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.JobApply;
import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class JobApplyDAO {
    /**
     * 淇濆瓨鑱屼綅鐢宠淇℃伅
     *
     * @param jobid 鑱屼綅缂栧彿
     * @param applicantId 姹傝亴鑰呯紪鍙?     */
    public void save(String jobid, int applicantId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_jobapply("
                + "JOB_ID,APPLICANT_ID,APPLY_DATE,APPLY_STATE"
                + ") VALUES(?,?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(jobid));
            pstmt.setInt(2, applicantId);
            pstmt.setTimestamp(3, new Timestamp(new Date().getTime()));
            pstmt.setInt(4, 1);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    /**
     * 鏌ヨ姹傝亴鑰呯殑鑱屼綅鐢宠鍒楄〃
     *
     * @param applicantId 姹傝亴鑰呯紪鍙?     * @return 鑱屼綅鐢宠鍒楄〃
     */
    public List<JobApply> getJobApplyList(int applicantId) {
        List<JobApply> list = new ArrayList<JobApply>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT a.apply_id,a.apply_state,a.apply_date,j.job_id,j.job_name,c.company_id,c.company_name "
                + "FROM tb_jobapply a, tb_job j, tb_company c "
                + "WHERE a.job_id=j.job_id AND j.company_id=c.company_id "
                + "AND a.applicant_id = ? "
                + "ORDER BY a.apply_date DESC, a.apply_id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, applicantId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                JobApply ja = new JobApply();
                ja.setApplyId(rs.getInt(1));
                ja.setApplyState(rs.getInt(2));
                ja.setApplicantId(applicantId);
                ja.setApplyDate(rs.getTimestamp(3));

                Job job = new Job();
                job.setJobId(rs.getInt(4));
                job.setJobName(rs.getString(5));

                Company company = new Company();
                company.setCompanyId(rs.getInt(6));
                company.setCompanyName(rs.getString(7));
                job.setCompany(company);

                ja.setJob(job);
                list.add(ja);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public List<JobApply> query(String companyId, String jobId, String startDate, String endDate) {
        return queryPage(companyId, jobId, startDate, endDate, 1, Integer.MAX_VALUE);
    }

    public List<JobApply> queryPage(String companyId, String jobId, String startDate, String endDate,
                                    int pageNo, int pageSize) {
        List<JobApply> list = new ArrayList<JobApply>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            QueryCondition condition = buildCondition(companyId, jobId, startDate, endDate);
            String sql = "SELECT a.apply_id,a.apply_state,a.apply_date,"
                    + " j.job_id,j.job_name,c.applicant_id,d.basicinfo_id,d.realname"
                    + " FROM tb_jobapply a"
                    + " INNER JOIN tb_job j ON a.job_id=j.job_id"
                    + " INNER JOIN tb_applicant c ON a.applicant_id=c.applicant_id"
                    + " INNER JOIN tb_resume_basicinfo d ON c.applicant_id=d.applicant_id"
                    + condition.whereSql
                    + " ORDER BY a.apply_date DESC, a.apply_id DESC LIMIT ?, ?";
            pstmt = conn.prepareStatement(sql);
            int index = setConditionParams(pstmt, condition, 1);
            int firstIndex = pageSize * (pageNo - 1);
            pstmt.setInt(index++, firstIndex);
            pstmt.setInt(index, pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(readJobApply(rs));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public int getRecordCount(String companyId, String jobId, String startDate, String endDate) {
        int recordCount = 0;
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            QueryCondition condition = buildCondition(companyId, jobId, startDate, endDate);
            String sql = "SELECT COUNT(*)"
                    + " FROM tb_jobapply a"
                    + " INNER JOIN tb_job j ON a.job_id=j.job_id"
                    + " INNER JOIN tb_applicant c ON a.applicant_id=c.applicant_id"
                    + " INNER JOIN tb_resume_basicinfo d ON c.applicant_id=d.applicant_id"
                    + condition.whereSql;
            pstmt = conn.prepareStatement(sql);
            setConditionParams(pstmt, condition, 1);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                recordCount = rs.getInt(1);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return recordCount;
    }

    public boolean updateApplyState(int applyId, int applyState) {
        return updateApplyState(applyId, applyState, 0);
    }

    public boolean updateApplyState(int applyId, int applyState, int companyId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "UPDATE tb_jobapply a SET a.apply_state = ? WHERE a.apply_id = ?";
        if (companyId > 0) {
            sql += " AND EXISTS (SELECT 1 FROM tb_job j WHERE j.job_id = a.job_id AND j.company_id = ?)";
        }
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, applyState);
            pstmt.setInt(2, applyId);
            if (companyId > 0) {
                pstmt.setInt(3, companyId);
            }
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
        return false;
    }

    private QueryCondition buildCondition(String companyId, String jobId, String startDate, String endDate) {
        QueryCondition condition = new QueryCondition();
        condition.companyId = parseInt(companyId);
        condition.jobId = parseInt(jobId);
        condition.startDate = normalize(startDate);
        condition.endDate = normalize(endDate);

        StringBuffer where = new StringBuffer(" WHERE 1=1");
        if (condition.companyId != 0) {
            where.append(" AND j.company_id = ?");
        }
        if (condition.jobId != 0) {
            where.append(" AND a.job_id = ?");
        }
        if (!"".equals(condition.startDate)) {
            where.append(" AND a.apply_date >= ?");
        }
        if (!"".equals(condition.endDate)) {
            where.append(" AND a.apply_date <= ?");
        }
        condition.whereSql = where.toString();
        return condition;
    }

    private int setConditionParams(PreparedStatement pstmt, QueryCondition condition, int index)
            throws SQLException {
        if (condition.companyId != 0) {
            pstmt.setInt(index++, condition.companyId);
        }
        if (condition.jobId != 0) {
            pstmt.setInt(index++, condition.jobId);
        }
        if (!"".equals(condition.startDate)) {
            pstmt.setString(index++, condition.startDate);
        }
        if (!"".equals(condition.endDate)) {
            pstmt.setString(index++, condition.endDate);
        }
        return index;
    }

    private JobApply readJobApply(ResultSet rs) throws SQLException {
        JobApply ja = new JobApply();
        ja.setApplyId(rs.getInt(1));
        ja.setApplyState(rs.getInt(2));
        ja.setApplyDate(rs.getTimestamp(3));
        ja.setJobId(rs.getInt(4));
        ja.setApplicantId(rs.getInt(6));

        Job job = new Job();
        job.setJobId(rs.getInt(4));
        job.setJobName(rs.getString(5));

        Applicant applicant = new Applicant();
        applicant.setApplicantId(rs.getInt(6));

        ResumeBasicinfo resume = new ResumeBasicinfo();
        resume.setBasicinfoId(rs.getInt(7));
        resume.setRealName(rs.getString(8));
        applicant.setResume(resume);

        ja.setJob(job);
        ja.setApplicant(applicant);
        return ja;
    }

    private int parseInt(String value) {
        if (value == null || "".equals(value)) {
            return 0;
        }
        return Integer.parseInt(value);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    private static class QueryCondition {
        private int companyId;
        private int jobId;
        private String startDate;
        private String endDate;
        private String whereSql;
    }
}

