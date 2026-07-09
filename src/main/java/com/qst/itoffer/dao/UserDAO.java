package com.qst.itoffer.dao;

import com.qst.itoffer.bean.User;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class UserDAO {
    public Optional<User> login(String userLogname, String userPwd) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        User u = null;
        if (conn == null) {
            return Optional.empty();
        }
        String sql = "SELECT user_id,user_realname,user_email,user_role,user_state,user_company_id "
                + "FROM tb_users WHERE user_logname=? and user_pwd=?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userLogname);
            pstmt.setString(2, userPwd);
            rs = pstmt.executeQuery();
            if(rs.next()){
                u = new User();
                u.setUserId(rs.getInt(1));
                u.setUserRealname(rs.getString(2));
                u.setUserEmail(rs.getString(3));
                u.setUserRole(rs.getInt(4));
                u.setUserState(rs.getInt(5));
                u.setUserCompanyId(rs.getInt(6));
                u.setUserLogname(userLogname);
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to query user login", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return Optional.ofNullable(u);
    }

    public List<User> getUserPageList(int pageNo, int pageSize) {
        int firstIndex = pageSize * (pageNo - 1);
        List<User> list = new ArrayList<User>();
        Connection connection = DBUtil.getConnection();
        if (connection == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT user_id, user_logname, user_realname, user_email, user_role, user_state, user_company_id "
                    + "FROM tb_users LIMIT ?, ?";
            pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, firstIndex);
            pstmt.setInt(2, pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt(1));
                u.setUserLogname(rs.getString(2));
                u.setUserRealname(rs.getString(3));
                u.setUserEmail(rs.getString(4));
                u.setUserRole(rs.getInt(5));
                u.setUserState(rs.getInt(6));
                u.setUserCompanyId(rs.getInt(7));
                list.add(u);
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to query user page list", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, connection);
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
            String sql = "SELECT count(*) FROM tb_users";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                recordCount = rs.getInt(1);
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to count user records", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return recordCount;
    }

    public void save(User user) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_users(user_logname,user_pwd,user_realname,user_email,user_role,user_state,user_company_id"
                + ") VALUES(?,?,?,?,?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUserLogname());
            pstmt.setString(2, user.getUserPwd());
            pstmt.setString(3, user.getUserRealname());
            pstmt.setString(4, user.getUserEmail());
            pstmt.setInt(5, user.getUserRole());
            pstmt.setInt(6, user.getUserState());
            pstmt.setInt(7, user.getUserCompanyId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Failed to save user", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public User selectById(int uid) {
        User u = new User();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT user_id, user_logname, user_realname, user_email, user_role, user_state, user_company_id "
                + "FROM tb_users WHERE user_id = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, uid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                u.setUserId(rs.getInt(1));
                u.setUserLogname(rs.getString(2));
                u.setUserRealname(rs.getString(3));
                u.setUserEmail(rs.getString(4));
                u.setUserRole(rs.getInt(5));
                u.setUserState(rs.getInt(6));
                u.setUserCompanyId(rs.getInt(7));
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to select user by id", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return u;
    }

    public void delete(int uid) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "DELETE FROM tb_users WHERE user_id = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, uid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Failed to delete user", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public void update(User user) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "UPDATE tb_users SET user_realname=?, user_email=?, user_role=?, user_state=?, user_company_id=? "
                + "WHERE user_id=?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUserRealname());
            pstmt.setString(2, user.getUserEmail());
            pstmt.setInt(3, user.getUserRole());
            pstmt.setInt(4, user.getUserState());
            pstmt.setInt(5, user.getUserCompanyId());
            pstmt.setInt(6, user.getUserId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Failed to update user", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public boolean changePassword(int userId, String oldPwd, String newPwd) {
        boolean success = false;
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String checkSql = "SELECT user_id FROM tb_users WHERE user_id=? AND user_pwd=?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setInt(1, userId);
            pstmt.setString(2, oldPwd);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                DBUtil.closeJDBC(rs, pstmt, null);
                rs = null;
                String updateSql = "UPDATE tb_users SET user_pwd=? WHERE user_id=?";
                pstmt = conn.prepareStatement(updateSql);
                pstmt.setString(1, newPwd);
                pstmt.setInt(2, userId);
                success = pstmt.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to change user password", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return success;
    }

    public Map<Integer, Integer> countByRole() {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT user_role,COUNT(*) FROM tb_users GROUP BY user_role";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                map.put(rs.getInt(1), rs.getInt(2));
            }
        } catch (SQLException e) {
            DBUtil.logException("Failed to count users by role", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return map;
    }

}

