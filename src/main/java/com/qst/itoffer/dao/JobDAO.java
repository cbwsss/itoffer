package com.qst.itoffer.dao;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    public List<Job> selectAll() {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        PreparedStatement pstmt2 = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        try {
            String sql = "SELECT tb_job.*,company_name "
                    + "FROM tb_job "
                    + "INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id";
            pstmt = conn.prepareStatement(sql);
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs2, pstmt2, null);
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 根据企业编号或职位名称进行职位信息以及该职位申请人数的查询
     *
     * @param companyId 企业编号，0表示不按企业筛选
     * @param jobName 职位名称，空字符串表示不按职位名称筛选
     * @return 职位列表
     */
    public List<Job> query(int companyId, String jobName) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs2, pstmt2, null);
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 根据企业编号查询此企业的所有招聘职位
     *
     * @param companyID 企业编号，0表示查询所有企业职位
     * @return 职位列表
     */
    public List<Job> selectJobNameByCompany(int companyID) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public List<Job> getJobListByCompanyID(String companyID) {
        List<Job> list = new ArrayList<Job>();
        Connection conn = DBUtil.getConnection();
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    /**
     * 根据职位编号查询职位详细信息
     *
     * @param jobid 职位编号
     * @return 职位信息
     */
    public Job getJobByID(String jobid) {
        Job job = new Job();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT tb_job.*,company_pic "
                    + "FROM tb_job "
                    + "INNER JOIN tb_company ON tb_job.company_id = tb_company.company_id "
                    + "WHERE job_id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(jobid));
            rs = pstmt.executeQuery();
            if (rs.next()) {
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
                company.setCompanyPic(rs.getString("company_pic"));
                job.setCompany(company);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return job;
    }
}
