-- 用户表（t_sys_user）- 按需求文档规范
CREATE TABLE IF NOT EXISTS t_sys_user (
  user_id VARCHAR(32) PRIMARY KEY COMMENT '用户ID（学号/工号）',
  user_name VARCHAR(64) NOT NULL COMMENT '用户姓名',
  password VARCHAR(128) NOT NULL COMMENT '加密存储密码（BCrypt算法）',
  role VARCHAR(16) NOT NULL COMMENT '角色：USER_STU/USER_MON/USER_TCH/USER_ADM',
  college_id VARCHAR(32) NOT NULL COMMENT '所属学院ID',
  contact_info VARCHAR(64) COMMENT '联系方式',
  status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 学院信息表（t_college_info）
CREATE TABLE IF NOT EXISTS t_college_info (
  college_id VARCHAR(32) PRIMARY KEY COMMENT '学院ID',
  college_name VARCHAR(64) NOT NULL COMMENT '学院名称',
  director_id VARCHAR(32) COMMENT '负责人ID（辅导员ID）',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  FOREIGN KEY (director_id) REFERENCES t_sys_user(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学院信息表';

-- 考评规则表（t_evaluation_rule）
CREATE TABLE IF NOT EXISTS t_evaluation_rule (
  rule_id VARCHAR(32) PRIMARY KEY COMMENT '规则ID',
  college_id VARCHAR(32) NOT NULL COMMENT '学院ID',
  indicators JSON NOT NULL COMMENT '考评指标集合：[{"name":"学业成绩","weight":55},{"name":"社会实践","weight":20}]',
  semester VARCHAR(32) NOT NULL COMMENT '生效学期（如2025-2026-1）',
  status VARCHAR(16) DEFAULT 'ENABLED' COMMENT '状态：ENABLED/DISABLED',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  FOREIGN KEY (college_id) REFERENCES t_college_info(college_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考评规则配置表';

-- 加分记录表（t_score_record）
CREATE TABLE IF NOT EXISTS t_score_record (
  record_id VARCHAR(32) PRIMARY KEY COMMENT '记录ID',
  user_id VARCHAR(32) NOT NULL COMMENT '用户ID',
  rule_id VARCHAR(32) NOT NULL COMMENT '关联规则ID',
  material_path VARCHAR(256) NOT NULL COMMENT '材料存储路径',
  material_type VARCHAR(16) NOT NULL COMMENT '材料类型：PDF/JPG',
  reason VARCHAR(200) COMMENT '加分事由',
  status VARCHAR(16) NOT NULL COMMENT '状态：PENDING_MON/PENDING_TCH/PASS/REJECT',
  score DECIMAL(5,2) DEFAULT 0 COMMENT '最终加分值',
  submit_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  FOREIGN KEY (user_id) REFERENCES t_sys_user(user_id),
  FOREIGN KEY (rule_id) REFERENCES t_evaluation_rule(rule_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考评加分记录表';

-- 审核流程表（t_audit_flow）
CREATE TABLE IF NOT EXISTS t_audit_flow (
  audit_id VARCHAR(32) PRIMARY KEY COMMENT '审核ID',
  record_id VARCHAR(32) NOT NULL COMMENT '关联加分记录ID',
  auditor_id VARCHAR(32) NOT NULL COMMENT '审核人ID',
  audit_opinion VARCHAR(100) COMMENT '审核意见',
  audit_status VARCHAR(16) NOT NULL COMMENT '审核状态：PASS/REJECT',
  audit_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '审核时间',
  FOREIGN KEY (record_id) REFERENCES t_score_record(record_id),
  FOREIGN KEY (auditor_id) REFERENCES t_sys_user(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审核流程记录表';

-- 学生信息表（t_student_info）
CREATE TABLE IF NOT EXISTS t_student_info (
  student_id VARCHAR(32) PRIMARY KEY COMMENT '学生ID（学号）',
  user_id VARCHAR(32) NOT NULL COMMENT '关联用户ID',
  student_name VARCHAR(64) NOT NULL COMMENT '学生姓名',
  gender VARCHAR(10) COMMENT '性别',
  class_name VARCHAR(64) COMMENT '班级名称',
  major VARCHAR(64) COMMENT '专业',
  grade VARCHAR(10) COMMENT '年级',
  college_id VARCHAR(32) NOT NULL COMMENT '所属学院ID',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  FOREIGN KEY (user_id) REFERENCES t_sys_user(user_id),
  FOREIGN KEY (college_id) REFERENCES t_college_info(college_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';

-- 申诉表（t_appeal）
CREATE TABLE IF NOT EXISTS t_appeal (
  appeal_id VARCHAR(32) PRIMARY KEY COMMENT '申诉ID',
  record_id VARCHAR(32) NOT NULL COMMENT '关联加分记录ID',
  student_id VARCHAR(32) NOT NULL COMMENT '学生ID',
  appeal_reason VARCHAR(500) NOT NULL COMMENT '申诉理由',
  status VARCHAR(16) DEFAULT 'PENDING' COMMENT '状态：PENDING/APPROVED/REJECTED',
  process_result VARCHAR(500) COMMENT '处理结果',
  process_by VARCHAR(32) COMMENT '处理人ID',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  process_time DATETIME COMMENT '处理时间',
  FOREIGN KEY (record_id) REFERENCES t_score_record(record_id),
  FOREIGN KEY (student_id) REFERENCES t_sys_user(user_id),
  FOREIGN KEY (process_by) REFERENCES t_sys_user(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='申诉表';

-- 索引设计
-- 注意：外键会自动创建索引，以下索引仅在需要时手动创建
-- 如果重复执行SQL出现索引重复错误，可以注释掉以下索引创建语句

-- 用户表索引（可选，外键已自动创建）
-- CREATE INDEX idx_sys_user_role ON t_sys_user(role);
-- CREATE INDEX idx_sys_user_college ON t_sys_user(college_id);

-- 加分记录表索引（可选，外键已自动创建）
-- CREATE INDEX idx_score_record_user ON t_score_record(user_id);
-- CREATE INDEX idx_score_record_status ON t_score_record(status);
-- CREATE INDEX idx_score_record_submit_time ON t_score_record(submit_time);

-- 审核流程表索引（可选，外键已自动创建）
-- CREATE INDEX idx_audit_flow_record ON t_audit_flow(record_id);
-- CREATE INDEX idx_audit_flow_auditor ON t_audit_flow(auditor_id);

-- 插入学院信息
INSERT IGNORE INTO t_college_info (college_id, college_name, director_id) VALUES
('COLLEGE_CS', '计算机学院', NULL),
('COLLEGE_EE', '电子工程学院', NULL),
('COLLEGE_MATH', '数学学院', NULL);

-- 插入用户（按新角色体系）
INSERT IGNORE INTO t_sys_user (user_id, user_name, password, role, college_id, contact_info, status) VALUES
('ADM001', '系统管理员', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_ADM', 'COLLEGE_CS', 'admin@university.edu', 1),
('TCH001', '李辅导员', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_TCH', 'COLLEGE_CS', 'teacher@university.edu', 1),
('MON001', '张班委', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_MON', 'COLLEGE_CS', 'monitor@university.edu', 1),
('STU001', '王学生', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_STU', 'COLLEGE_CS', 'student@university.edu', 1);

-- 更新学院负责人
UPDATE t_college_info SET director_id = 'TCH001' WHERE college_id = 'COLLEGE_CS';

-- 插入考评规则
INSERT IGNORE INTO t_evaluation_rule (rule_id, college_id, indicators, semester, status) VALUES
('RULE_CS_2025_1', 'COLLEGE_CS', '[{"name":"学业成绩","weight":55},{"name":"社会实践","weight":20},{"name":"科技创新","weight":15},{"name":"文体活动","weight":10}]', '2025-2026-1', 'ENABLED');

-- 插入学生信息
INSERT IGNORE INTO t_student_info (student_id, user_id, student_name, gender, class_name, major, grade, college_id) VALUES
('2021001234', 'STU001', '王学生', '男', '计算机科学与技术2021-1班', '计算机科学与技术', '2021', 'COLLEGE_CS');

-- 插入示例加分记录
INSERT IGNORE INTO t_score_record (record_id, user_id, rule_id, material_path, material_type, reason, status, score) VALUES
('REC001', 'STU001', 'RULE_CS_2025_1', '/uploads/2024/STU001/certificate.pdf', 'PDF', '获得校级三好学生', 'PENDING_MON', 0);

-- 插入示例申诉
INSERT IGNORE INTO t_appeal (appeal_id, record_id, student_id, appeal_reason, status) VALUES
('APP001', 'REC001', 'STU001', '材料审核有误，请重新审核', 'PENDING');

-- ========================================
-- 补充旧系统兼容表（保持现有Service和Controller正常工作）
-- ========================================

-- 用户表（t_user）- 兼容旧的User实体类
CREATE TABLE IF NOT EXISTS t_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
  username VARCHAR(64) NOT NULL UNIQUE COMMENT '用户名（学号/工号）',
  password VARCHAR(128) NOT NULL COMMENT '加密密码',
  role_id BIGINT COMMENT '角色ID',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  real_name VARCHAR(64) COMMENT '真实姓名',
  email VARCHAR(128) COMMENT '邮箱',
  phone VARCHAR(20) COMMENT '电话',
  status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表（兼容旧系统）';

-- 角色表（t_role）
CREATE TABLE IF NOT EXISTS t_role (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '角色ID',
  role_name VARCHAR(64) NOT NULL COMMENT '角色名称',
  role_key VARCHAR(32) NOT NULL COMMENT '角色权限字符串',
  description VARCHAR(200) COMMENT '角色描述',
  status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 考评项目表（t_evaluation_item）
CREATE TABLE IF NOT EXISTS t_evaluation_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '项目ID',
  system_id BIGINT COMMENT '关联测评体系主表',
  parent_id BIGINT DEFAULT 0 COMMENT '父级项目ID，用于层级结构',
  item_name VARCHAR(128) NOT NULL COMMENT '项目名称',
  weight DECIMAL(5,2) DEFAULT 0.00 COMMENT '权重',
  score_rule TEXT COMMENT '评分规则描述',
  item_type TINYINT DEFAULT 1 COMMENT '项目类型：0-模块，1-具体项目',
  max_score INT DEFAULT 100 COMMENT '满分值',
  sort_order INT DEFAULT 0 COMMENT '排序',
  status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考评项目表';

-- ========================================
-- 兼容表初始数据
-- ========================================

-- 插入角色数据
INSERT IGNORE INTO t_role (id, role_name, role_key, description, status) VALUES
(1, '管理员', 'admin', '系统管理员，拥有所有权限', 1),
(2, '学生', 'student', '学生用户，可以提交材料和查看成绩', 1),
(3, '辅导员', 'teacher', '辅导员，可以审核学生材料', 1),
(4, '班委', 'monitor', '班委，可以初审学生材料', 1);

-- 插入用户数据（与t_sys_user对应）
INSERT IGNORE INTO t_user (id, username, password, role_id, real_name, email, status) VALUES
(1, '系统管理员', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 1, '系统管理员', 'admin@university.edu', 1),
(2, '丁学生', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '丁学生', 'student@university.edu', 1),
(3, '李辅导员', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 3, '李辅导员', 'teacher@university.edu', 1),
(4, '张委委', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 4, '张委委', 'monitor@university.edu', 1);

-- 测评体系表（t_evaluation_system）
CREATE TABLE IF NOT EXISTS t_evaluation_system (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '测评体系ID',
  system_name VARCHAR(128) NOT NULL COMMENT '测评体系名称',
  academic_year VARCHAR(16) NOT NULL COMMENT '学年，如2023-2024',
  semester TINYINT NOT NULL COMMENT '学期，1表示第一学期，2表示第二学期',
  description TEXT COMMENT '测评体系描述',
  status TINYINT DEFAULT 0 COMMENT '状态：0-未启用，1-已启用，2-已结束',
  start_time DATETIME COMMENT '开始时间',
  end_time DATETIME COMMENT '结束时间',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  creator_id BIGINT COMMENT '创建者ID'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='测评体系表';

-- 学生成绩明细表（t_student_score_detail）
CREATE TABLE IF NOT EXISTS t_student_score_detail (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '成绩明细ID',
  student_id BIGINT NOT NULL COMMENT '学生ID',
  system_id BIGINT NOT NULL COMMENT '测评体系ID',
  item_id BIGINT NOT NULL COMMENT '测评项目ID',
  score DECIMAL(5,2) DEFAULT 0.00 COMMENT '得分',
  evidence_url VARCHAR(500) COMMENT '证明材料URL',
  description TEXT COMMENT '申请说明',
  status TINYINT DEFAULT 0 COMMENT '状态：0-待提交，1-待审核，2-已通过，3-已驳回',
  audit_comment TEXT COMMENT '审核意见',
  audit_by BIGINT COMMENT '审核人ID',
  submit_time DATETIME COMMENT '提交时间',
  audit_time DATETIME COMMENT '审核时间',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生成绩明细表';

-- 确保t_student_score_detail表有audit_by字段（如果表已存在但缺少字段）
SET @column_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
                     WHERE TABLE_SCHEMA = DATABASE()
                     AND TABLE_NAME = 't_student_score_detail'
                     AND COLUMN_NAME = 'audit_by');
SET @sql = IF(@column_exists = 0,
              'ALTER TABLE t_student_score_detail ADD COLUMN audit_by BIGINT COMMENT ''审核人ID''',
              'SELECT ''Column audit_by already exists'' as msg');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 学生总成绩表（t_student_total_score）
CREATE TABLE IF NOT EXISTS t_student_total_score (
  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '总成绩ID',
  student_id BIGINT NOT NULL COMMENT '学生ID',
  system_id BIGINT NOT NULL COMMENT '测评体系ID',
  total_score DECIMAL(8,2) DEFAULT 0.00 COMMENT '总分',
  moral_score DECIMAL(6,2) DEFAULT 0.00 COMMENT '思想品德分',
  study_score DECIMAL(6,2) DEFAULT 0.00 COMMENT '学习成绩分',
  practice_score DECIMAL(6,2) DEFAULT 0.00 COMMENT '社会实践分',
  innovation_score DECIMAL(6,2) DEFAULT 0.00 COMMENT '创新创业分',
  other_score DECIMAL(6,2) DEFAULT 0.00 COMMENT '其他加分',
  ranking INT COMMENT '排名',
  academic_year VARCHAR(16) COMMENT '学年',
  semester TINYINT COMMENT '学期',
  status TINYINT DEFAULT 0 COMMENT '状态：0-计算中，1-已完成，2-已公示',
  calculate_time DATETIME COMMENT '计算时间',
  publish_time DATETIME COMMENT '发布时间',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生总成绩表';

-- 确保t_student_total_score表有publish_time字段（如果表已存在但缺少字段）
SET @column_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
                     WHERE TABLE_SCHEMA = DATABASE()
                     AND TABLE_NAME = 't_student_total_score'
                     AND COLUMN_NAME = 'publish_time');
SET @sql = IF(@column_exists = 0,
              'ALTER TABLE t_student_total_score ADD COLUMN publish_time DATETIME COMMENT ''发布时间''',
              'SELECT ''Column publish_time already exists'' as msg');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 添加外键约束
-- 注意：大部分外键约束已在CREATE TABLE时定义
-- 为避免重复执行时的约束重复错误，以下语句已注释
-- 如需要可以手动执行

-- ALTER TABLE t_user ADD CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES t_role(id);
-- ALTER TABLE t_evaluation_item ADD CONSTRAINT fk_item_system FOREIGN KEY (system_id) REFERENCES t_evaluation_system(id);
-- ALTER TABLE t_student_score_detail ADD CONSTRAINT fk_score_student FOREIGN KEY (student_id) REFERENCES t_user(id);
-- ALTER TABLE t_student_score_detail ADD CONSTRAINT fk_score_system FOREIGN KEY (system_id) REFERENCES t_evaluation_system(id);
-- ALTER TABLE t_student_score_detail ADD CONSTRAINT fk_score_item FOREIGN KEY (item_id) REFERENCES t_evaluation_item(id);
-- ALTER TABLE t_student_total_score ADD CONSTRAINT fk_total_student FOREIGN KEY (student_id) REFERENCES t_user(id);
-- ALTER TABLE t_student_total_score ADD CONSTRAINT fk_total_system FOREIGN KEY (system_id) REFERENCES t_evaluation_system(id);

-- ========================================
-- 补充表初始数据
-- ========================================

-- 插入测评体系数据
INSERT IGNORE INTO t_evaluation_system (id, system_name, academic_year, semester, description, status, start_time, end_time, creator_id) VALUES
(1, '2023-2024学年第一学期综合测评', '2023-2024', 1, '2023-2024学年第一学期学生综合素质测评体系', 1, '2023-09-01 00:00:00', '2024-01-31 23:59:59', 1),
(2, '2023-2024学年第二学期综合测评', '2023-2024', 2, '2023-2024学年第二学期学生综合素质测评体系', 0, '2024-02-01 00:00:00', '2024-07-31 23:59:59', 1);

-- 插入测评项目数据（关联到测评体系）
INSERT IGNORE INTO t_evaluation_item (id, system_id, parent_id, item_name, weight, score_rule, item_type, max_score, sort_order, status) VALUES
(1, 1, 0, '思想品德', 0.20, '思想品德评分规则', 0, 100, 1, 1),
(2, 1, 1, '政治表现', 0.50, '政治表现评分细则', 1, 50, 1, 1),
(3, 1, 1, '道德修养', 0.50, '道德修养评分细则', 1, 50, 2, 1),
(4, 1, 0, '学习成绩', 0.60, '学习成绩评分规则', 0, 100, 2, 1),
(5, 1, 4, '专业课成绩', 0.80, '专业课成绩评分细则', 1, 80, 1, 1),
(6, 1, 4, '公共课成绩', 0.20, '公共课成绩评分细则', 1, 20, 2, 1),
(7, 1, 0, '社会实践', 0.15, '社会实践评分规则', 0, 100, 3, 1),
(8, 1, 7, '志愿服务', 0.60, '志愿服务评分细则', 1, 60, 1, 1),
(9, 1, 7, '社会调研', 0.40, '社会调研评分细则', 1, 40, 2, 1),
(10, 1, 0, '创新创业', 0.05, '创新创业评分规则', 0, 100, 4, 1);

-- ========================================
-- 丰富的测试数据
-- ========================================

-- 添加更多用户数据（学生、老师、班委）
INSERT IGNORE INTO t_user (id, username, password, role_id, real_name, email, status) VALUES
(5, '张三', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '张三', 'zhangsan@university.edu', 1),
(6, '李四', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '李四', 'lisi@university.edu', 1),
(7, '王五', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '王五', 'wangwu@university.edu', 1),
(8, '赵六', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '赵六', 'zhaoliu@university.edu', 1),
(9, '孙七', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '孙七', 'sunqi@university.edu', 1),
(10, '周八', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '周八', 'zhouba@university.edu', 1),
(11, '吴九', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '吴九', 'wujiu@university.edu', 1),
(12, '郑十', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, '郑十', 'zhengshi@university.edu', 1),
(13, '陈老师', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 3, '陈老师', 'chenteacher@university.edu', 1),
(14, '刘班委', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 4, '刘班委', 'liumonitor@university.edu', 1);

-- 插入学生总成绩数据（多个学生的成绩）
INSERT IGNORE INTO t_student_total_score (student_id, system_id, total_score, moral_score, study_score, practice_score, innovation_score, other_score, ranking, academic_year, semester, status, calculate_time, publish_time) VALUES
-- 第一学期成绩
(1, 1, 89.50, 18.5, 36.2, 22.8, 12.0, 0.00, 1, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(2, 1, 87.30, 17.8, 35.1, 21.4, 13.0, 0.00, 2, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(5, 1, 85.80, 17.2, 34.5, 20.8, 13.3, 0.00, 3, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(6, 1, 83.60, 16.8, 33.2, 20.1, 13.5, 0.00, 4, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(7, 1, 82.40, 16.5, 32.8, 19.7, 13.4, 0.00, 5, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(8, 1, 81.20, 16.2, 32.1, 19.3, 13.6, 0.00, 6, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(9, 1, 79.90, 15.8, 31.5, 18.9, 13.7, 0.00, 7, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(10, 1, 78.50, 15.5, 30.8, 18.5, 13.7, 0.00, 8, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(11, 1, 77.20, 15.2, 30.2, 18.1, 13.7, 0.00, 9, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
(12, 1, 75.80, 14.8, 29.5, 17.8, 13.7, 0.00, 10, '2023-2024', 1, 2, '2024-01-15 10:00:00', '2024-01-20 09:00:00'),
-- 第二学期成绩（部分学生）
(1, 2, 91.20, 18.8, 37.5, 23.2, 11.7, 0.00, 1, '2023-2024', 2, 1, '2024-07-10 14:00:00', NULL),
(2, 2, 88.90, 18.2, 36.8, 22.1, 11.8, 0.00, 2, '2023-2024', 2, 1, '2024-07-10 14:00:00', NULL),
(5, 2, 86.40, 17.5, 35.2, 21.5, 12.2, 0.00, 3, '2023-2024', 2, 1, '2024-07-10 14:00:00', NULL);

-- 插入学生成绩明细数据（具体的加分项目）
INSERT IGNORE INTO t_student_score_detail (student_id, system_id, item_id, score, evidence_url, description, status, audit_comment, audit_by, submit_time, audit_time) VALUES
-- 张三的成绩明细
(5, 1, 2, 45.0, '/uploads/2024/zhangsan/politics_cert.pdf', '参加党课学习并获得优秀学员证书', 2, '材料真实有效，表现优秀', 3, '2023-10-15 09:30:00', '2023-10-18 14:20:00'),
(5, 1, 3, 48.0, '/uploads/2024/zhangsan/volunteer_cert.pdf', '参与社区志愿服务累计120小时', 2, '志愿服务时长充足，态度积极', 3, '2023-10-16 10:15:00', '2023-10-19 16:45:00'),
(5, 1, 5, 78.5, '/uploads/2024/zhangsan/grade_report.pdf', '专业课平均分78.5分', 2, '成绩真实', 3, '2023-11-01 08:00:00', '2023-11-03 09:30:00'),
(5, 1, 8, 35.0, '/uploads/2024/zhangsan/volunteer_activity.pdf', '组织班级志愿服务活动', 2, '组织能力强，活动效果好', 3, '2023-11-15 14:30:00', '2023-11-18 11:20:00'),
-- 李四的成绩明细
(6, 1, 2, 42.0, '/uploads/2024/lisi/politics_study.pdf', '积极参与政治理论学习', 2, '学习态度认真', 3, '2023-10-20 11:00:00', '2023-10-23 15:30:00'),
(6, 1, 5, 82.3, '/uploads/2024/lisi/academic_record.pdf', '专业课平均分82.3分', 2, '学习成绩优秀', 3, '2023-11-02 09:15:00', '2023-11-05 10:45:00'),
(6, 1, 8, 30.0, '/uploads/2024/lisi/community_service.pdf', '参与社区服务活动', 1, NULL, NULL, '2023-11-20 16:20:00', NULL),
-- 王五的成绩明细
(7, 1, 2, 40.0, '/uploads/2024/wangwu/political_activity.pdf', '参加政治学习活动', 2, '参与积极', 3, '2023-10-25 13:45:00', '2023-10-28 09:15:00'),
(7, 1, 5, 75.8, '/uploads/2024/wangwu/transcript.pdf', '学期成绩单', 2, '成绩合格', 3, '2023-11-03 10:30:00', '2023-11-06 14:20:00'),
(7, 1, 9, 25.0, '/uploads/2024/wangwu/research_report.pdf', '参与社会调研项目', 1, NULL, NULL, '2023-11-25 15:10:00', NULL),
-- 待审核的申请
(8, 1, 2, 38.0, '/uploads/2024/zhaoliu/party_study.pdf', '参加入党积极分子培训', 1, NULL, NULL, '2023-12-01 09:00:00', NULL),
(9, 1, 5, 73.2, '/uploads/2024/sunqi/grades.pdf', '期末考试成绩', 1, NULL, NULL, '2023-12-05 11:30:00', NULL),
(10, 1, 8, 28.0, '/uploads/2024/zhouba/volunteer.pdf', '参与敬老院志愿服务', 0, NULL, NULL, '2023-12-10 14:15:00', NULL);

-- 插入申诉数据（Appeal表）
INSERT IGNORE INTO t_appeal (appeal_id, record_id, student_id, appeal_reason, status, process_result, process_by, create_time, process_time) VALUES
('APP_001', 'REC001', 'STU001', '我提交的志愿服务证明材料完整，但被驳回，请重新审核', 'PENDING', NULL, NULL, '2023-11-20 10:30:00', NULL),
('APP_002', 'REC002', '5', '专业课成绩计算有误，实际平均分应为80.5分', 'APPROVED', '经核实，成绩计算确实有误，已重新计算', '3', '2023-11-25 14:20:00', '2023-11-28 16:45:00'),
('APP_003', 'REC003', '6', '社会实践活动时长统计不准确，应为150小时', 'REJECTED', '经审核，提交的证明材料不足以支持申诉理由', '3', '2023-12-01 09:15:00', '2023-12-05 11:30:00'),
('APP_004', 'REC004', '7', '创新创业项目获奖证书未被认可，请重新评估', 'PENDING', NULL, NULL, '2023-12-08 15:40:00', NULL);

-- 插入更多新系统用户数据
INSERT IGNORE INTO t_sys_user (user_id, user_name, password, role, college_id, contact_info, status) VALUES
('STU002', '张三丰', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_STU', 'COLLEGE_CS', 'zhangsanfeng@university.edu', 1),
('STU003', '李小龙', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_STU', 'COLLEGE_CS', 'lixiaolong@university.edu', 1),
('STU004', '王大锤', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_STU', 'COLLEGE_EE', 'wangdachui@university.edu', 1),
('STU005', '赵铁柱', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_STU', 'COLLEGE_EE', 'zhaotiezhu@university.edu', 1),
('TCH002', '王教授', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_TCH', 'COLLEGE_EE', 'wangprof@university.edu', 1),
('MON002', '陈班长', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 'USER_MON', 'COLLEGE_EE', 'chenmonitor@university.edu', 1);

-- 插入学生信息数据
INSERT IGNORE INTO t_student_info (student_id, user_id, student_name, gender, class_name, major, grade, college_id) VALUES
('2021001235', 'STU002', '张三丰', '男', '计算机科学与技术2021-1班', '计算机科学与技术', '2021', 'COLLEGE_CS'),
('2021001236', 'STU003', '李小龙', '男', '计算机科学与技术2021-2班', '计算机科学与技术', '2021', 'COLLEGE_CS'),
('2021002001', 'STU004', '王大锤', '男', '电子工程2021-1班', '电子工程', '2021', 'COLLEGE_EE'),
('2021002002', 'STU005', '赵铁柱', '男', '电子工程2021-1班', '电子工程', '2021', 'COLLEGE_EE');

-- 插入更多考评规则
INSERT IGNORE INTO t_evaluation_rule (rule_id, college_id, indicators, semester, status) VALUES
('RULE_EE_2025_1', 'COLLEGE_EE', '[{"name":"学业成绩","weight":60},{"name":"实验技能","weight":25},{"name":"创新项目","weight":15}]', '2025-2026-1', 'ENABLED'),
('RULE_MATH_2025_1', 'COLLEGE_MATH', '[{"name":"理论成绩","weight":70},{"name":"数学建模","weight":20},{"name":"学术论文","weight":10}]', '2025-2026-1', 'ENABLED');

-- 插入加分记录数据
INSERT IGNORE INTO t_score_record (record_id, user_id, rule_id, material_path, material_type, reason, status, score, submit_time, update_time) VALUES
('REC002', 'STU002', 'RULE_CS_2025_1', '/uploads/2024/STU002/innovation_award.pdf', 'PDF', '获得全国大学生创新创业大赛二等奖', 'PASS', 15.0, '2024-03-15 10:30:00', '2024-03-20 14:45:00'),
('REC003', 'STU003', 'RULE_CS_2025_1', '/uploads/2024/STU003/volunteer_certificate.pdf', 'PDF', '参与社区志愿服务200小时', 'PASS', 8.0, '2024-03-18 09:15:00', '2024-03-22 16:20:00'),
('REC004', 'STU004', 'RULE_EE_2025_1', '/uploads/2024/STU004/competition_award.jpg', 'JPG', '电子设计竞赛省级一等奖', 'PENDING_TCH', 0, '2024-03-20 11:45:00', '2024-03-20 11:45:00'),
('REC005', 'STU005', 'RULE_EE_2025_1', '/uploads/2024/STU005/research_paper.pdf', 'PDF', '发表学术论文一篇', 'PENDING_MON', 0, '2024-03-22 14:20:00', '2024-03-22 14:20:00'),
('REC006', 'STU002', 'RULE_CS_2025_1', '/uploads/2024/STU002/leadership_cert.pdf', 'PDF', '担任学生会主席一年', 'REJECT', 0, '2024-03-25 08:30:00', '2024-03-28 10:15:00');

-- 插入审核流程数据
INSERT IGNORE INTO t_audit_flow (audit_id, record_id, auditor_id, audit_opinion, audit_status, audit_time) VALUES
('AUD001', 'REC002', 'MON001', '材料真实，创新项目具有较高价值', 'PASS', '2024-03-18 15:30:00'),
('AUD002', 'REC002', 'TCH001', '确认获奖证书真实有效，同意加分', 'PASS', '2024-03-20 14:45:00'),
('AUD003', 'REC003', 'MON001', '志愿服务时长充足，证明材料完整', 'PASS', '2024-03-20 10:20:00'),
('AUD004', 'REC003', 'TCH001', '志愿服务表现优秀，同意加分', 'PASS', '2024-03-22 16:20:00'),
('AUD005', 'REC006', 'MON001', '任职时间不足一年，不符合加分标准', 'REJECT', '2024-03-28 10:15:00');

-- 插入更多申诉记录
INSERT IGNORE INTO t_appeal (appeal_id, record_id, student_id, appeal_reason, status, process_result, process_by, create_time, process_time) VALUES
('APP_005', 'REC006', 'STU002', '我担任学生会主席虽然不足一年，但工作表现突出，组织了多项重要活动', 'PENDING', NULL, NULL, '2024-03-30 09:45:00', NULL),
('APP_006', 'REC004', 'STU004', '电子设计竞赛获奖证书已补充提交，请重新审核', 'APPROVED', '补充材料完整，确认获奖真实，同意加分', 'TCH002', '2024-04-01 14:30:00', '2024-04-05 11:20:00');

