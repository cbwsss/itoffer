package com.qst.itoffer.dao;

import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.util.DBUtil;
import com.qst.itoffer.util.TextEncodingUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ResumeDAO {

    public int getRecordCount() {
        int recordCount = 0;
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT count(*) FROM tb_resume_basicinfo";
            pstmt = conn.prepareStatement(sql);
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

    public List<ResumeBasicinfo> getPageList(int pageNo, int pageSize) {
        int firstIndex = pageSize * (pageNo - 1);
        List<ResumeBasicinfo> list = new ArrayList<ResumeBasicinfo>();
        Connection connection = DBUtil.getConnection();
        if (connection == null) {
            return list;
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            ensureResumeStateColumn(connection);
            pstmt = connection.prepareStatement(
                    "SELECT basicinfo_id,realname,telephone,email,job_experience,job_intension,resume_state "
                            + "FROM tb_resume_basicinfo LIMIT ?,?");
            pstmt.setInt(1, firstIndex);
            pstmt.setInt(2, pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ResumeBasicinfo resume = new ResumeBasicinfo();
                resume.setBasicinfoId(rs.getInt("basicinfo_id"));
                resume.setRealName(TextEncodingUtil.fixMojibake(rs.getString("realname")));
                resume.setTelephone(rs.getString("telephone"));
                resume.setEmail(rs.getString("email"));
                resume.setJobExperience(TextEncodingUtil.normalizeJobExperience(rs.getString("job_experience")));
                resume.setJobIntension(TextEncodingUtil.fixMojibake(rs.getString("job_intension")));
                resume.setResumeState(rs.getInt("resume_state"));
                list.add(resume);
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, connection);
        }
        return list;
    }

    public ResumeBasicinfo selectBasicinfoByID(int resumeId) {
        ResumeBasicinfo resume = new ResumeBasicinfo();
        String sql = "SELECT * FROM tb_resume_basicinfo WHERE basicinfo_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            ensureResumeStateColumn(conn);
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, resumeId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                resume.setBasicinfoId(rs.getInt("basicinfo_id"));
                resume.setBirthday(rs.getDate("birthday"));
                resume.setCurrentLoc(TextEncodingUtil.fixMojibake(rs.getString("current_loc")));
                resume.setEmail(rs.getString("email"));
                resume.setGender(TextEncodingUtil.normalizeGender(rs.getString("gender")));
                resume.setHeadShot(rs.getString("head_shot"));
                resume.setJobExperience(TextEncodingUtil.normalizeJobExperience(rs.getString("job_experience")));
                resume.setJobIntension(TextEncodingUtil.fixMojibake(rs.getString("job_intension")));
                resume.setRealName(TextEncodingUtil.fixMojibake(rs.getString("realname")));
                resume.setResidentLoc(TextEncodingUtil.fixMojibake(rs.getString("resident_loc")));
                resume.setTelephone(rs.getString("telephone"));
                resume.setResumeState(rs.getInt("resume_state"));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return resume;
    }

    public ResumeBasicinfo selectBasicinfoByApplicantID(int applicantID) {
        ResumeBasicinfo resume = new ResumeBasicinfo();
        String sql = "SELECT * FROM tb_resume_basicinfo WHERE applicant_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            ensureResumeStateColumn(conn);
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, applicantID);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                resume.setBasicinfoId(rs.getInt("basicinfo_id"));
                resume.setBirthday(rs.getDate("birthday"));
                resume.setCurrentLoc(TextEncodingUtil.fixMojibake(rs.getString("current_loc")));
                resume.setEmail(rs.getString("email"));
                resume.setGender(TextEncodingUtil.normalizeGender(rs.getString("gender")));
                resume.setHeadShot(rs.getString("head_shot"));
                resume.setJobExperience(TextEncodingUtil.normalizeJobExperience(rs.getString("job_experience")));
                resume.setJobIntension(TextEncodingUtil.fixMojibake(rs.getString("job_intension")));
                resume.setRealName(TextEncodingUtil.fixMojibake(rs.getString("realname")));
                resume.setResidentLoc(TextEncodingUtil.fixMojibake(rs.getString("resident_loc")));
                resume.setTelephone(rs.getString("telephone"));
                resume.setResumeState(rs.getInt("resume_state"));
            }
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return resume;
    }

    public int add(ResumeBasicinfo basicinfo, int applicantID) {
        int basicinfoID = 0;
        String sql = "INSERT INTO tb_resume_basicinfo("
                + "realname, gender, birthday, current_loc, "
                + "resident_loc, telephone, email, job_intension, job_experience, head_shot, applicant_id, resume_state) "
                + "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            ensureResumeStateColumn(conn);
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, basicinfo.getRealName());
            pstmt.setString(2, basicinfo.getGender());
            pstmt.setTimestamp(3, basicinfo.getBirthday() == null ? null
                    : new Timestamp(basicinfo.getBirthday().getTime()));
            pstmt.setString(4, basicinfo.getCurrentLoc());
            pstmt.setString(5, basicinfo.getResidentLoc());
            pstmt.setString(6, basicinfo.getTelephone());
            pstmt.setString(7, basicinfo.getEmail());
            pstmt.setString(8, basicinfo.getJobIntension());
            pstmt.setString(9, basicinfo.getJobExperience());
            pstmt.setString(10, basicinfo.getHeadShot());
            pstmt.setInt(11, applicantID);
            pstmt.setInt(12, 1);
            pstmt.executeUpdate();

            DBUtil.closeJDBC(null, pstmt, null);
            pstmt = conn.prepareStatement("SELECT MAX(basicinfo_id) FROM tb_resume_basicinfo");
            rs = pstmt.executeQuery();
            if (rs.next()) {
                basicinfoID = rs.getInt(1);
            }
            conn.commit();
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException e1) {
                DBUtil.logException("Database operation failed", e1);
            }
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(rs, pstmt, conn);
        }
        return basicinfoID;
    }

    public void update(ResumeBasicinfo basicinfo) {
        String sql = "UPDATE tb_resume_basicinfo "
                + "SET realname=?, gender=?, birthday=?, current_loc=?, resident_loc=?, "
                + "telephone=?, email=?, job_intension=?, job_experience=? "
                + "WHERE basicinfo_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            ensureResumeStateColumn(conn);
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, basicinfo.getRealName());
            pstmt.setString(2, basicinfo.getGender());
            pstmt.setTimestamp(3, basicinfo.getBirthday() == null ? null
                    : new Timestamp(basicinfo.getBirthday().getTime()));
            pstmt.setString(4, basicinfo.getCurrentLoc());
            pstmt.setString(5, basicinfo.getResidentLoc());
            pstmt.setString(6, basicinfo.getTelephone());
            pstmt.setString(7, basicinfo.getEmail());
            pstmt.setString(8, basicinfo.getJobIntension());
            pstmt.setString(9, basicinfo.getJobExperience());
            pstmt.setInt(10, basicinfo.getBasicinfoId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public void updateHeadShot(int basicinfoId, String newFileName) {
        String sql = "UPDATE tb_resume_basicinfo SET head_shot=? WHERE basicinfo_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newFileName);
            pstmt.setInt(2, basicinfoId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    public void updateResumeState(int basicinfoId, int resumeState) {
        String sql = "UPDATE tb_resume_basicinfo SET resume_state=? WHERE basicinfo_id=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, resumeState);
            pstmt.setInt(2, basicinfoId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            DBUtil.logException("Database operation failed", e);
        } finally {
            DBUtil.closeJDBC(null, pstmt, conn);
        }
    }

    private void ensureResumeStateColumn(Connection conn) {
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            stmt.executeUpdate("ALTER TABLE tb_resume_basicinfo ADD COLUMN resume_state INT DEFAULT 1");
        } catch (SQLException e) {
            if (e.getErrorCode() != 1060) {
                DBUtil.logException("Database operation failed", e);
            }
        } finally {
            DBUtil.closeJDBC(null, stmt, null);
        }
    }
}

