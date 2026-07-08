package com.qst.itoffer.dao;

import com.qst.itoffer.bean.ResumeAttachment;
import com.qst.itoffer.bean.ResumeEducation;
import com.qst.itoffer.bean.ResumeProject;
import com.qst.itoffer.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ResumeExtraDAO {

    public void saveEducation(ResumeEducation education) {
        ensureTables();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_resume_education(basicinfo_id,school,study_time,degree,major) VALUES(?,?,?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, education.getBasicinfoId());
            pstmt.setString(2, education.getSchool());
            pstmt.setString(3, education.getStudyTime());
            pstmt.setString(4, education.getDegree());
            pstmt.setString(5, education.getMajor());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public List<ResumeEducation> listEducation(int basicinfoId) {
        ensureTables();
        List<ResumeEducation> list = new ArrayList<ResumeEducation>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT id,basicinfo_id,school,study_time,degree,major FROM tb_resume_education WHERE basicinfo_id=? ORDER BY id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, basicinfoId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ResumeEducation education = new ResumeEducation();
                education.setId(rs.getInt("id"));
                education.setBasicinfoId(rs.getInt("basicinfo_id"));
                education.setSchool(rs.getString("school"));
                education.setStudyTime(rs.getString("study_time"));
                education.setDegree(rs.getString("degree"));
                education.setMajor(rs.getString("major"));
                list.add(education);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public void saveProject(ResumeProject project) {
        ensureTables();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_resume_project(basicinfo_id,project_name,project_time,position) VALUES(?,?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, project.getBasicinfoId());
            pstmt.setString(2, project.getProjectName());
            pstmt.setString(3, project.getProjectTime());
            pstmt.setString(4, project.getPosition());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public List<ResumeProject> listProject(int basicinfoId) {
        ensureTables();
        List<ResumeProject> list = new ArrayList<ResumeProject>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT id,basicinfo_id,project_name,project_time,position FROM tb_resume_project WHERE basicinfo_id=? ORDER BY id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, basicinfoId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ResumeProject project = new ResumeProject();
                project.setId(rs.getInt("id"));
                project.setBasicinfoId(rs.getInt("basicinfo_id"));
                project.setProjectName(rs.getString("project_name"));
                project.setProjectTime(rs.getString("project_time"));
                project.setPosition(rs.getString("position"));
                list.add(project);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    public void saveAttachment(ResumeAttachment attachment) {
        ensureTables();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO tb_resume_attachment(basicinfo_id,file_name,file_path) VALUES(?,?,?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, attachment.getBasicinfoId());
            pstmt.setString(2, attachment.getFileName());
            pstmt.setString(3, attachment.getFilePath());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public List<ResumeAttachment> listAttachment(int basicinfoId) {
        ensureTables();
        List<ResumeAttachment> list = new ArrayList<ResumeAttachment>();
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT id,basicinfo_id,file_name,file_path FROM tb_resume_attachment WHERE basicinfo_id=? ORDER BY id DESC";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, basicinfoId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ResumeAttachment attachment = new ResumeAttachment();
                attachment.setId(rs.getInt("id"));
                attachment.setBasicinfoId(rs.getInt("basicinfo_id"));
                attachment.setFileName(rs.getString("file_name"));
                attachment.setFilePath(rs.getString("file_path"));
                list.add(attachment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return list;
    }

    private void ensureTables() {
        Connection conn = DBUtil.getConnection();
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tb_resume_education("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "basicinfo_id INT NOT NULL,"
                    + "school VARCHAR(100),"
                    + "study_time VARCHAR(100),"
                    + "degree VARCHAR(50),"
                    + "major VARCHAR(100))");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tb_resume_project("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "basicinfo_id INT NOT NULL,"
                    + "project_name VARCHAR(100),"
                    + "project_time VARCHAR(100),"
                    + "position VARCHAR(100))");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tb_resume_attachment("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "basicinfo_id INT NOT NULL,"
                    + "file_name VARCHAR(255),"
                    + "file_path VARCHAR(255))");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeJDBC(null, stmt, conn);
        }
    }
}
