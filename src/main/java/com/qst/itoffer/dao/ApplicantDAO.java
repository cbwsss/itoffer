package com.qst.itoffer.dao;

import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

public class ApplicantDAO {
    public int login(String email, String password) {
        int applicantID = 0;
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT applicant_id FROM tb_applicant WHERE applicant_email=? AND applicant_pwd=?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                applicantID = rs.getInt("applicant_id");
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return applicantID;
    }

    public int isExistResume(int applicantID) {
        int resumeID = 0;
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT basicinfo_id FROM tb_resume_basicinfo WHERE applicant_id=?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, applicantID);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                resumeID = rs.getInt(1);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return resumeID;
    }

    public boolean isExistEmail(String email) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM tb_applicant WHERE applicant_email=?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return false;
    }

    public void save(String email, String password) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_applicant(applicant_email,applicant_pwd,applicant_registdate) VALUES(?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            pstmt.setTimestamp(3, new Timestamp(new Date().getTime()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }
}

