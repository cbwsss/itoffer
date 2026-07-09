-- ITOFFER project showcase data.
-- This script replaces the business demo resources with a small, clean dataset.
-- It keeps only typical users, companies, jobs, resumes, and applications for project demonstration.

USE itoffer;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE IF NOT EXISTS tb_resume_education(
  id INT PRIMARY KEY AUTO_INCREMENT,
  basicinfo_id INT NOT NULL,
  school VARCHAR(100),
  study_time VARCHAR(100),
  degree VARCHAR(50),
  major VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS tb_resume_project(
  id INT PRIMARY KEY AUTO_INCREMENT,
  basicinfo_id INT NOT NULL,
  project_name VARCHAR(100),
  project_time VARCHAR(100),
  position VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS tb_resume_attachment(
  id INT PRIMARY KEY AUTO_INCREMENT,
  basicinfo_id INT NOT NULL,
  file_name VARCHAR(255),
  file_path VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS tb_resume_project_experience(
  PROJECT_ID INT PRIMARY KEY,
  BASICINFO_ID INT,
  PROJECT_NAME VARCHAR(50),
  PROJECT_PERIOD VARCHAR(50),
  JOB_TITLE VARCHAR(50),
  JOB_DESC VARCHAR(255)
);

DELETE FROM tb_jobapply;
DELETE FROM tb_resume_attachment;
DELETE FROM tb_resume_project;
DELETE FROM tb_resume_education;
DELETE FROM tb_resume_project_experience;
DELETE FROM tb_resume_basicinfo;
DELETE FROM tb_applicant;
DELETE FROM tb_job;
DELETE FROM tb_users;
DELETE FROM tb_company;

ALTER TABLE tb_company AUTO_INCREMENT = 1;
ALTER TABLE tb_job AUTO_INCREMENT = 1;
ALTER TABLE tb_applicant AUTO_INCREMENT = 1;
ALTER TABLE tb_resume_basicinfo AUTO_INCREMENT = 1;
ALTER TABLE tb_jobapply AUTO_INCREMENT = 1;
ALTER TABLE tb_users AUTO_INCREMENT = 1;
ALTER TABLE tb_resume_education AUTO_INCREMENT = 1;
ALTER TABLE tb_resume_project AUTO_INCREMENT = 1;
ALTER TABLE tb_resume_attachment AUTO_INCREMENT = 1;

INSERT INTO tb_company
(COMPANY_ID, COMPANY_NAME, COMPANY_AREA, COMPANY_SIZE, COMPANY_TYPE, COMPANY_BRIEF, COMPANY_STATE, COMPANY_SORT, COMPANY_VIEWNUM, COMPANY_PIC)
VALUES
(101, '星澜云科', '北京', '100-499人', '互联网/软件', '演示用互联网企业，主要招聘Java、前端、测试等技术岗位。', 1, 120, '320', '635508802169230812.jpg'),
(102, '青禾教育科技', '北京', '50-99人', '教育科技', '演示用教育科技企业，提供信息技术课程和校园数字化平台。', 1, 118, '286', '635170123249913750.jpg'),
(103, '招商数科银行中心', '深圳', '1000人以上', '银行/金融科技', '演示用银行科技中心，招聘金融科技、数据和管培生方向。', 1, 116, '412', '635086129655240312.jpg'),
(104, '中科政企云', '西安', '500-999人', '国企/信息化', '演示用国企信息化单位，承接政企门户、数据治理和安全建设。', 1, 114, '238', '1687247440767.jpg'),
(105, '海蓝外企服务', '上海', '500-999人', '外企/企业服务', '演示用外企技术服务公司，包含海外技术支持和跨境系统实施岗位。', 1, 112, '267', '1687247428061.jpg'),
(106, '云启数据', '杭州', '100-499人', '大数据/人工智能', '演示用数据智能企业，招聘数据分析、算法助理和数据开发岗位。', 1, 110, '301', '635508802169230812.jpg'),
(107, '晨舟电商', '广州', '100-499人', '电子商务', '演示用电商企业，招聘产品运营、后端开发和UI设计岗位。', 2, 80, '124', '635170123249913750.jpg'),
(108, '凌岳信息系统', '成都', '50-99人', '系统集成', '演示用系统集成企业，保留结束状态用于后台状态演示。', 3, 70, '96', '635086129655240312.jpg');

INSERT INTO tb_job
(JOB_ID, COMPANY_ID, JOB_NAME, JOB_HIRINGNUM, JOB_SALARY, JOB_AREA, JOB_DESC, JOB_ENDTIME, JOB_STATE)
VALUES
(1001, 101, 'Java开发工程师', 5, '10K-18K', '北京', '负责招聘系统、权限模块和后台接口开发，要求熟悉Java、JSP、Servlet、MySQL。', '2026-12-31 23:59:59', 1),
(1002, 101, '前端开发实习生', 3, '180-250/天', '北京', '参与首页、招聘列表和后台管理页面开发，熟悉HTML、CSS、JavaScript优先。', '2026-11-30 23:59:59', 1),
(1003, 101, '软件测试工程师', 2, '7K-12K', '北京', '负责功能测试、回归测试、缺陷跟踪和测试报告编写。', '2026-10-31 23:59:59', 2),
(1004, 102, '信息技术教师', 4, '9K-15K', '北京', '负责高中信息技术、Python基础和项目实践课程教学，适合教师分类演示。', '2026-12-20 23:59:59', 1),
(1005, 102, '计算机课程教研员', 2, '11K-16K', '北京', '负责课程设计、教学案例编写和项目式学习资源建设。', '2026-12-15 23:59:59', 1),
(1006, 103, '银行科技管培生', 8, '16K-26K', '深圳', '银行科技方向轮岗培养，覆盖后端开发、数据分析和金融业务系统。', '2026-12-25 23:59:59', 1),
(1007, 103, '金融数据分析师', 3, '14K-22K', '深圳', '负责指标体系、风控数据分析和经营报表建设，熟悉SQL优先。', '2026-11-25 23:59:59', 1),
(1008, 103, '支付系统开发工程师', 3, '15K-24K', '深圳', '参与支付、清结算和账户系统开发，要求理解事务和接口联调。', '2026-10-20 23:59:59', 1),
(1009, 104, '国企信息化工程师', 5, '9K-15K', '西安', '参与政企门户、审批流和数据管理系统建设，适合国企分类演示。', '2026-12-18 23:59:59', 1),
(1010, 104, '网络安全运维工程师', 2, '10K-16K', '西安', '负责服务器巡检、漏洞修复、日志分析和安全基线检查。', '2026-11-18 23:59:59', 1),
(1011, 105, '海外技术支持工程师', 4, '13K-22K', '上海', '负责海外客户技术支持、英文文档和跨时区问题跟进，适合外企分类演示。', '2026-12-22 23:59:59', 1),
(1012, 105, '跨境项目实施顾问', 3, '12K-20K', '上海', '负责跨境项目需求调研、系统配置、客户培训和上线支持。', '2026-11-22 23:59:59', 1),
(1013, 106, '数据分析师', 3, '11K-18K', '杭州', '负责业务数据清洗、指标分析和可视化看板建设。', '2026-12-10 23:59:59', 1),
(1014, 106, '算法工程师助理', 2, '13K-22K', '杭州', '协助完成推荐、分类和文本分析实验，要求有Python基础。', '2026-11-10 23:59:59', 1),
(1015, 106, '数据开发工程师', 3, '13K-21K', '杭州', '负责数据采集、清洗、任务调度和SQL优化。', '2026-12-28 23:59:59', 1),
(1016, 107, '产品运营专员', 3, '7K-12K', '广州', '负责活动配置、用户增长和数据复盘，保留暂停企业用于后台状态演示。', '2026-10-18 23:59:59', 1),
(1017, 107, 'UI设计实习生', 2, '150-220/天', '广州', '负责后台系统页面、图标和活动视觉设计。', '2026-09-30 23:59:59', 1),
(1018, 108, '项目助理', 2, '6K-9K', '成都', '协助项目经理整理会议纪要和交付文档，保留结束企业用于后台状态演示。', '2026-08-31 23:59:59', 3);

INSERT INTO tb_users
(USER_ID, USER_LOGNAME, USER_PWD, USER_REALNAME, USER_EMAIL, USER_ROLE, USER_STATE, USER_COMPANY_ID)
VALUES
(1, 'admin', '123456', '系统管理员', 'admin@itoffer.local', 3, 1, 0),
(2, 'hr_star', '123456', '星澜HR', 'hr.star@itoffer.local', 2, 1, 101),
(3, 'hr_bank', '123456', '银行HR', 'hr.bank@itoffer.local', 2, 1, 103),
(4, 'operator', '123456', '运营专员', 'operator@itoffer.local', 1, 1, 0),
(5, 'disabled', '123456', '禁用账号', 'disabled@itoffer.local', 1, 0, 0);

INSERT INTO tb_applicant
(APPLICANT_ID, APPLICANT_EMAIL, APPLICANT_PWD, APPLICANT_REGISTDATE)
VALUES
(201, 'student_java@itoffer.local', '123456', '2026-06-01 09:00:00'),
(202, 'student_teacher@itoffer.local', '123456', '2026-06-02 10:00:00'),
(203, 'student_data@itoffer.local', '123456', '2026-06-03 11:00:00'),
(204, 'student_incomplete@itoffer.local', '123456', '2026-06-04 12:00:00');

INSERT INTO tb_resume_basicinfo
(BASICINFO_ID, APPLICANT_ID, REALNAME, GENDER, BIRTHDAY, CURRENT_LOC, RESIDENT_LOC, TELEPHONE, EMAIL, JOB_INTENSION, JOB_EXPERIENCE, HEAD_SHOT, resume_state)
VALUES
(301, 201, '陈安然', '女', '1999-04-12', '北京', '河北石家庄', '13800010001', 'student_java@itoffer.local', 'Java开发工程师', '2年', 'QST.jpg', 2),
(302, 202, '李明远', '男', '2000-09-21', '北京', '山东济南', '13800010002', 'student_teacher@itoffer.local', '信息技术教师', '应届毕业生', '1687247187442.jpg', 1),
(303, 203, '周可欣', '女', '1998-12-03', '杭州', '浙江宁波', '13800010003', 'student_data@itoffer.local', '数据分析师', '3年', '1687242778161.jpg', 2),
(304, 204, '许清扬', '男', '2001-08-23', '成都', '四川绵阳', '13800010004', 'student_incomplete@itoffer.local', '', '', '1605931013851.jpg', 3);

INSERT INTO tb_resume_education
(id, basicinfo_id, school, study_time, degree, major)
VALUES
(1, 301, '华北软件学院', '2017.09-2021.06', '本科', '软件工程'),
(2, 302, '北京师范信息学院', '2018.09-2022.06', '本科', '教育技术学'),
(3, 303, '浙江数据学院', '2016.09-2020.06', '本科', '数据科学与大数据技术');

INSERT INTO tb_resume_project
(id, basicinfo_id, project_name, project_time, position)
VALUES
(1, 301, '招聘管理系统', '2024.03-2024.10', '后端开发'),
(2, 302, 'Python课程案例库', '2025.02-2025.06', '课程设计'),
(3, 303, '销售数据分析看板', '2024.01-2024.06', '数据分析');

INSERT INTO tb_resume_attachment
(id, basicinfo_id, file_name, file_path)
VALUES
(1, 301, '陈安然_Java开发简历.pdf', '/upload/resume/java_resume.pdf'),
(2, 303, '周可欣_数据分析作品集.pdf', '/upload/resume/data_portfolio.pdf');

INSERT INTO tb_jobapply
(APPLY_ID, JOB_ID, APPLICANT_ID, APPLY_DATE, APPLY_STATE)
VALUES
(401, 1001, 201, '2026-07-01 09:30:00', 3),
(402, 1006, 201, '2026-07-02 10:20:00', 1),
(403, 1004, 202, '2026-07-03 14:00:00', 1),
(404, 1013, 203, '2026-07-04 15:30:00', 2),
(405, 1007, 203, '2026-07-05 16:10:00', 3),
(406, 1018, 204, '2026-07-06 11:00:00', 1);

SET FOREIGN_KEY_CHECKS = 1;

SELECT 'showcase seed import complete' AS message,
       (SELECT COUNT(*) FROM tb_users) AS users_count,
       (SELECT COUNT(*) FROM tb_applicant) AS applicants_count,
       (SELECT COUNT(*) FROM tb_company) AS companies_count,
       (SELECT COUNT(*) FROM tb_job) AS jobs_count,
       (SELECT COUNT(*) FROM tb_resume_basicinfo) AS resumes_count,
       (SELECT COUNT(*) FROM tb_jobapply) AS applications_count;
