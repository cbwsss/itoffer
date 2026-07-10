package com.qst.itoffer.dao;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO {
    public List<Company> selectAll() {
        List<Company> list = new ArrayList<Company>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT company_id, company_name, company_area, company_size, company_type, "
                + "company_state, company_sort, company_viewnum FROM tb_company ORDER BY company_id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Company company = new Company();
                company.setCompanyId(rs.getInt(1));
                company.setCompanyName(rs.getString(2));
                company.setCompanyArea(rs.getString(3));
                company.setCompanySize(rs.getString(4));
                company.setCompanyType(rs.getString(5));
                company.setCompanyState(rs.getInt(6));
                company.setCompanySort(rs.getInt(7));
                company.setCompanyViewnum(rs.getInt(8));
                list.add(company);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public List<Company> getCompanyPageList(int pageNo, int pageSize) {
        int firstIndex = pageSize * (pageNo - 1);
        List<Company> list = new ArrayList<Company>();
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT company_id, company_name, company_area, company_size, company_type, "
                + "company_state, company_sort, company_viewnum FROM tb_company "
                + "ORDER BY company_id DESC LIMIT ?, ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, firstIndex);
            pstmt.setInt(2, pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Company company = new Company();
                company.setCompanyId(rs.getInt(1));
                company.setCompanyName(rs.getString(2));
                company.setCompanyArea(rs.getString(3));
                company.setCompanySize(rs.getString(4));
                company.setCompanyType(rs.getString(5));
                company.setCompanyState(rs.getInt(6));
                company.setCompanySort(rs.getInt(7));
                company.setCompanyViewnum(rs.getInt(8));
                list.add(company);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public int getRecordCount() {
        int recordCount = 0;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return recordCount;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conn.prepareStatement("SELECT count(*) FROM tb_company");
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

    public List<Company> getHomeCompanyPageList(int pageNo, int pageSize) {
        return getHomeCompanyPageList(pageNo, pageSize, null);
    }

    public List<Company> getHomeCompanyPageList(int pageNo, int pageSize, String keyword) {
        int firstIndex = pageSize * (pageNo - 1);
        List<Company> list = new ArrayList<Company>();
        Connection connection = DBUtil.getConnection();
        if (connection == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT tb_company.company_id,tb_company.company_name,tb_company.company_area,"
                    + "tb_company.company_size,tb_company.company_type,tb_company.company_pic,"
                    + "tb_job.job_id,tb_job.job_name,tb_job.job_salary,tb_job.job_area,tb_job.job_endtime "
                    + "FROM tb_company "
                    + "LEFT JOIN tb_job ON tb_job.company_id = tb_company.company_id "
                    + "WHERE tb_company.company_state = 1 "
                    + "AND tb_job.job_id IN ("
                    + "SELECT MAX(job_id) FROM tb_job WHERE job_state = 1 GROUP BY company_id"
                    + ") ";
            boolean hasKeyword = keyword != null && !"".equals(keyword.trim());
            if (hasKeyword) {
                sql += "AND (tb_company.company_name LIKE ? OR tb_job.job_name LIKE ? OR tb_job.job_area LIKE ?) ";
            }
            sql += "ORDER BY tb_company.company_sort DESC,tb_company.company_id DESC LIMIT ?,?";
            pstmt = connection.prepareStatement(sql);
            int index = 1;
            if (hasKeyword) {
                String keywordLike = "%" + keyword.trim() + "%";
                pstmt.setString(index++, keywordLike);
                pstmt.setString(index++, keywordLike);
                pstmt.setString(index++, keywordLike);
            }
            pstmt.setInt(index++, firstIndex);
            pstmt.setInt(index, pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Company company = new Company();
                Job job = new Job();
                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                company.setCompanyArea(rs.getString("company_area"));
                company.setCompanySize(rs.getString("company_size"));
                company.setCompanyType(rs.getString("company_type"));
                company.setCompanyPic(rs.getString("company_pic"));
                job.setJobId(rs.getInt("job_id"));
                job.setJobName(rs.getString("job_name"));
                job.setJobSalary(rs.getString("job_salary"));
                job.setJobArea(rs.getString("job_area"));
                job.setJobEnddate(rs.getTimestamp("job_endtime"));
                company.getJobs().add(job);
                list.add(company);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, connection);
        }
        return list;
    }

    public int getHomeRecordCount() {
        return getHomeRecordCount(null);
    }

    public int getHomeRecordCount(String keyword) {
        int recordCount = 0;
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return recordCount;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT COUNT(*) FROM tb_company "
                    + "LEFT JOIN tb_job ON tb_job.company_id = tb_company.company_id "
                    + "WHERE tb_company.company_state = 1 "
                    + "AND tb_job.job_id IN ("
                    + "SELECT MAX(job_id) FROM tb_job WHERE job_state = 1 GROUP BY company_id"
                    + ") ";
            boolean hasKeyword = keyword != null && !"".equals(keyword.trim());
            if (hasKeyword) {
                sql += "AND (tb_company.company_name LIKE ? OR tb_job.job_name LIKE ? OR tb_job.job_area LIKE ?) ";
            }
            pstmt = conn.prepareStatement(sql);
            if (hasKeyword) {
                String keywordLike = "%" + keyword.trim() + "%";
                pstmt.setString(1, keywordLike);
                pstmt.setString(2, keywordLike);
                pstmt.setString(3, keywordLike);
            }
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

    public boolean save(Company company) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_company("
                + "company_name,company_area,company_size,company_type,company_brief,company_state,company_sort,company_viewnum,company_pic"
                + ") VALUES(?,?,?,?,?,?,?,?,?)";
        try {
            if (conn == null) {
                return false;
            }
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, company.getCompanyName());
            pstmt.setString(2, company.getCompanyArea());
            pstmt.setString(3, company.getCompanySize());
            pstmt.setString(4, company.getCompanyType());
            pstmt.setString(5, company.getCompanyBrief());
            pstmt.setInt(6, company.getCompanyState());
            pstmt.setInt(7, company.getCompanySort());
            pstmt.setInt(8, company.getCompanyViewnum());
            pstmt.setString(9, company.getCompanyPic());
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public Company selectById(int companyId) {
        Company company = new Company();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM tb_company WHERE company_id = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, companyId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                company.setCompanyId(rs.getInt(1));
                company.setCompanyName(rs.getString(2));
                company.setCompanyArea(rs.getString(3));
                company.setCompanySize(rs.getString(4));
                company.setCompanyType(rs.getString(5));
                company.setCompanyBrief(rs.getString(6));
                company.setCompanyState(rs.getInt(7));
                company.setCompanySort(rs.getInt(8));
                company.setCompanyViewnum(rs.getInt(9));
                company.setCompanyPic(rs.getString(10));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return company;
    }

    public boolean update(Company company) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "UPDATE tb_company "
                + "SET company_name=?,company_area=?,company_size=?,company_type=?,company_brief=?,company_state=?,company_sort=?,company_viewnum=?,company_pic=? "
                + "WHERE company_id=?";
        try {
            if (conn == null) {
                return false;
            }
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, company.getCompanyName());
            pstmt.setString(2, company.getCompanyArea());
            pstmt.setString(3, company.getCompanySize());
            pstmt.setString(4, company.getCompanyType());
            pstmt.setString(5, company.getCompanyBrief());
            pstmt.setInt(6, company.getCompanyState());
            pstmt.setInt(7, company.getCompanySort());
            pstmt.setInt(8, company.getCompanyViewnum());
            pstmt.setString(9, company.getCompanyPic());
            pstmt.setInt(10, company.getCompanyId());
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    /**
     * 鏇存柊浼佷笟鐨勬祻瑙堟鏁?     *
     * @param id 浼佷笟缂栧彿
     */
    public void updateCompanyViewCount(int id) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "UPDATE tb_company "
                    + "SET company_viewnum=company_viewnum+1 "
                    + "WHERE company_id=? ";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
    }

    public boolean updateCompanyState(int companyId, int companyState) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "UPDATE tb_company SET company_state=? WHERE company_id=?";
        try {
            if (conn == null) {
                return false;
            }
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, companyState);
            pstmt.setInt(2, companyId);
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public boolean delete(int companyId) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            if (conn == null) {
                return false;
            }
            conn.setAutoCommit(false);

            // Remove dependent records first because the schema uses NO ACTION foreign keys.
            pstmt = conn.prepareStatement("DELETE a FROM tb_jobapply a "
                    + "INNER JOIN tb_job j ON a.job_id = j.job_id WHERE j.company_id = ?");
            pstmt.setInt(1, companyId);
            pstmt.executeUpdate();
            pstmt.close();

            pstmt = conn.prepareStatement("DELETE FROM tb_job WHERE company_id = ?");
            pstmt.setInt(1, companyId);
            pstmt.executeUpdate();
            pstmt.close();

            // Keep existing backend accounts usable after their company is removed.
            pstmt = conn.prepareStatement("UPDATE tb_users SET user_company_id = 0 WHERE user_company_id = ?");
            pstmt.setInt(1, companyId);
            pstmt.executeUpdate();
            pstmt.close();

            pstmt = conn.prepareStatement("DELETE FROM tb_company WHERE company_id = ?");
            pstmt.setInt(1, companyId);
            pstmt.executeUpdate();
            int affected = pstmt.getUpdateCount();
            conn.commit();
            return affected == 1;
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackException) {
                    DBUtil.logException("Failed to rollback company deletion", rollbackException);
                }
            }
            return false;
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public List<Company> selectAllCompanyName() {
        List<Company> list = new ArrayList<Company>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT company_id,company_name FROM tb_company ORDER BY company_id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Company company = new Company();
                company.setCompanyId(rs.getInt(1));
                company.setCompanyName(rs.getString(2));
                list.add(company);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }
}

