package com.qst.itoffer.dao;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JobDAO {

    public List<Job> selectAll() {
        return selectAll(0);
    }

    public List<Job> selectAll(int companyId) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        PreparedStatement pstmt2 = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        try {
            String sql = "SELECT tb_job.*,company_name "
                    + "FROM tb_job "
                    + "INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id "
                    + (companyId > 0 ? "WHERE tb_job.company_id = ?" : "");
            pstmt = conn.prepareStatement(sql);
            if (companyId > 0) {
                pstmt.setInt(1, companyId);
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();

                String sql2 = "SELECT COUNT(*) FROM tb_jobapply WHERE job_id = ?";
                pstmt2 = conn.prepareStatement(sql2);
                pstmt2.setInt(1, rs.getInt("job_id"));
                rs2 = pstmt2.executeQuery();
                if (rs2.next()) {
                    job.setApplyNum(rs2.getInt(1));
                } else {
                    job.setApplyNum(0);
                }

                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                job.setJobHiringnum(rs.getInt("job_hiringnum"));
                job.setJobEnddate(rs.getTimestamp("job_endtime"));
                job.setJobState(rs.getInt("job_state"));

                Company company = new Company();
                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                job.setCompany(company);

                list.add(job);

                DBUtil.closeJDBC(rs2, pstmt2, null);
                rs2 = null;
                pstmt2 = null;
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs2, pstmt2, null);
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 鏍规嵁浼佷笟缂栧彿鎴栬亴浣嶅悕绉拌繘琛岃亴浣嶄俊鎭互鍙婅鑱屼綅鐢宠浜烘暟鐨勬煡璇?     *
     * @param companyId 浼佷笟缂栧彿锛?琛ㄧず涓嶆寜浼佷笟绛涢€?     * @param jobName 鑱屼綅鍚嶇О锛岀┖瀛楃涓茶〃绀轰笉鎸夎亴浣嶅悕绉扮瓫閫?     * @return 鑱屼綅鍒楄〃
     */
    public List<Job> query(int companyId, String jobName) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        PreparedStatement pstmt2 = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        try {
            StringBuffer sql = new StringBuffer();
            sql.append("SELECT tb_job.*,company_name ");
            sql.append("FROM tb_job ");
            sql.append("INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id ");
            sql.append("WHERE 1=1 ");
            if (companyId != 0) {
                sql.append("AND tb_job.company_id = ? ");
            }
            if (jobName != null && !"".equals(jobName)) {
                sql.append("AND job_name LIKE ? ");
            }

            pstmt = conn.prepareStatement(sql.toString());
            int index = 1;
            if (companyId != 0) {
                pstmt.setInt(index++, companyId);
            }
            if (jobName != null && !"".equals(jobName)) {
                pstmt.setString(index, "%" + jobName + "%");
            }

            rs = pstmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();

                String sql2 = "SELECT COUNT(*) FROM tb_jobapply WHERE job_id = ?";
                pstmt2 = conn.prepareStatement(sql2);
                pstmt2.setInt(1, rs.getInt("job_id"));
                rs2 = pstmt2.executeQuery();
                if (rs2.next()) {
                    job.setApplyNum(rs2.getInt(1));
                } else {
                    job.setApplyNum(0);
                }

                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                job.setJobHiringnum(rs.getInt("job_hiringnum"));
                job.setJobEnddate(rs.getTimestamp("job_endtime"));
                job.setJobState(rs.getInt("job_state"));

                Company company = new Company();
                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                job.setCompany(company);

                list.add(job);

                DBUtil.closeJDBC(rs2, pstmt2, null);
                rs2 = null;
                pstmt2 = null;
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs2, pstmt2, null);
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 鏍规嵁浼佷笟缂栧彿鏌ヨ姝や紒涓氱殑鎵€鏈夋嫑鑱樿亴浣?     *
     * @param companyID 浼佷笟缂栧彿锛?琛ㄧず鏌ヨ鎵€鏈変紒涓氳亴浣?     * @return 鑱屼綅鍒楄〃
     */
    public List<Job> selectJobNameByCompany(int companyID) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT job_id,job_name FROM tb_job";
            if (companyID != 0) {
                sql += " WHERE company_id=?";
            }
            pstmt = conn.prepareStatement(sql);
            if (companyID != 0) {
                pstmt.setInt(1, companyID);
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                list.add(job);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public List<Job> getJobListByCompanyID(String companyID) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM tb_job WHERE company_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(companyID));
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                job.setJobSalary(rs.getString("job_salary"));
                job.setJobArea(rs.getString("job_area"));
                job.setJobHiringnum(rs.getInt("job_hiringnum"));
                job.setJobEnddate(rs.getTimestamp("job_endtime"));
                job.setJobState(rs.getInt("job_state"));
                list.add(job);
            }
        } catch (SQLException | NumberFormatException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 鏍规嵁鑱屼綅缂栧彿鏌ヨ鑱屼綅璇︾粏淇℃伅
     *
     * @param jobid 鑱屼綅缂栧彿
     * @return 鑱屼綅淇℃伅
     */
    public Optional<Job> getJobByID(String jobid) {
        Job job = null;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return Optional.empty();
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT tb_job.*,company_name,company_area,company_size,company_type,company_pic "
                    + "FROM tb_job "
                    + "INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id "
                    + "WHERE job_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(jobid));
            rs = pstmt.executeQuery();
            if (rs.next()) {
                job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                job.setJobHiringnum(rs.getInt("job_hiringnum"));
                job.setJobSalary(rs.getString("job_salary"));
                job.setJobArea(rs.getString("job_area"));
                job.setJobDesc(rs.getString("job_desc"));
                job.setJobEnddate(rs.getTimestamp("job_endtime"));
                job.setJobState(rs.getInt("job_state"));

                Company company = new Company();
                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                company.setCompanyArea(rs.getString("company_area"));
                company.setCompanySize(rs.getString("company_size"));
                company.setCompanyType(rs.getString("company_type"));
                company.setCompanyPic(rs.getString("company_pic"));
                job.setCompany(company);
            }
        } catch (SQLException | NumberFormatException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.ofNullable(job);
    }

    public Optional<Job> getManageJobById(int jobId, int companyId) {
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return Optional.empty();
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT tb_job.*, company_name, "
                    + "(SELECT COUNT(*) FROM tb_jobapply WHERE job_id = tb_job.job_id) AS apply_num "
                    + "FROM tb_job INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id "
                    + "WHERE tb_job.job_id = ?";
            if (companyId > 0) {
                sql += " AND tb_job.company_id = ?";
            }
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, jobId);
            if (companyId > 0) {
                pstmt.setInt(2, companyId);
            }
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(readManageJob(rs));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.empty();
    }

    public boolean save(Job job, int companyId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_job(company_id,job_name,job_hiringnum,job_salary,job_area,job_desc,job_endtime,job_state) "
                + "VALUES(?,?,?,?,?,?,?,?)";
        try {
            if (conn == null) {
                return false;
            }
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, companyId);
            pstmt.setString(2, job.getJobName());
            pstmt.setInt(3, job.getJobHiringnum());
            pstmt.setString(4, job.getJobSalary());
            pstmt.setString(5, job.getJobArea());
            pstmt.setString(6, job.getJobDesc());
            pstmt.setTimestamp(7, toTimestamp(job));
            pstmt.setInt(8, job.getJobState());
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public boolean update(Job job, int companyId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "UPDATE tb_job SET company_id=?,job_name=?,job_hiringnum=?,job_salary=?,job_area=?,"
                + "job_desc=?,job_endtime=?,job_state=? WHERE job_id=?";
        if (companyId > 0) {
            sql += " AND company_id=?";
        }
        try {
            if (conn == null) {
                return false;
            }
            pstmt = conn.prepareStatement(sql);
            int index = 1;
            pstmt.setInt(index++, companyId > 0 ? companyId : job.getCompany().getCompanyId());
            pstmt.setString(index++, job.getJobName());
            pstmt.setInt(index++, job.getJobHiringnum());
            pstmt.setString(index++, job.getJobSalary());
            pstmt.setString(index++, job.getJobArea());
            pstmt.setString(index++, job.getJobDesc());
            pstmt.setTimestamp(index++, toTimestamp(job));
            pstmt.setInt(index++, job.getJobState());
            pstmt.setInt(index++, job.getJobId());
            if (companyId > 0) {
                pstmt.setInt(index, companyId);
            }
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public boolean delete(int jobId, int companyId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            if (conn == null) {
                return false;
            }
            conn.setAutoCommit(false);

            String deleteApplySql = "DELETE a FROM tb_jobapply a INNER JOIN tb_job j ON a.job_id = j.job_id "
                    + "WHERE j.job_id = ?" + (companyId > 0 ? " AND j.company_id = ?" : "");
            pstmt = conn.prepareStatement(deleteApplySql);
            pstmt.setInt(1, jobId);
            if (companyId > 0) {
                pstmt.setInt(2, companyId);
            }
            pstmt.executeUpdate();
            pstmt.close();

            String deleteJobSql = "DELETE FROM tb_job WHERE job_id = ?" + (companyId > 0 ? " AND company_id = ?" : "");
            pstmt = conn.prepareStatement(deleteJobSql);
            pstmt.setInt(1, jobId);
            if (companyId > 0) {
                pstmt.setInt(2, companyId);
            }
            int affected = pstmt.executeUpdate();
            if (affected != 1) {
                conn.rollback();
                return false;
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackException) {
                    DBUtil.logException("Failed to rollback job deletion", rollbackException);
                }
            }
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    private Job readManageJob(ResultSet rs) throws SQLException {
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
        job.setCompany(company);
        return job;
    }

    private Timestamp toTimestamp(Job job) {
        return job.getJobEnddate() == null ? null : new Timestamp(job.getJobEnddate().getTime());
    }
}

