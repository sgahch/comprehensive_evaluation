-- 用户表
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    enabled BOOLEAN DEFAULT TRUE
);

-- 角色表
CREATE TABLE role (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(100)
);

-- 用户-角色关联表
CREATE TABLE user_role (
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (role_id) REFERENCES role(id)
);

-- 学生信息表
CREATE TABLE student_info (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_number VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL,
    gender VARCHAR(10),
    major VARCHAR(50),
    grade VARCHAR(10)
);

-- 评分项表
CREATE TABLE evaluation_item (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    max_score DECIMAL(5,2) NOT NULL
);

-- 学生单项成绩表
CREATE TABLE student_score_detail (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    item_id INT NOT NULL,
    score DECIMAL(5,2) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES student_info(id),
    FOREIGN KEY (item_id) REFERENCES evaluation_item(id)
);

-- 学生总成绩表
CREATE TABLE student_total_score (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    total_score DECIMAL(6,2) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES student_info(id)
);

-- 申诉表
CREATE TABLE appeal (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    content VARCHAR(255) NOT NULL,
    status VARCHAR(20) DEFAULT 'pending',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student_info(id)
);

-- 插入角色
INSERT INTO role (name, description) VALUES ('admin', '管理员'), ('student', '学生'), ('teacher', '教师');

-- 插入用户
INSERT INTO user (username, password, real_name, enabled) VALUES
('admin', 'admin123', '管理员', TRUE),
('student1', 'student123', '张三', TRUE),
('teacher1', 'teacher123', '李老师', TRUE);

-- 用户-角色关联
INSERT INTO user_role (user_id, role_id) VALUES (1, 1), (2, 2), (3, 3);

-- 插入学生信息
INSERT INTO student_info (student_number, name, gender, major, grade) VALUES
('20230001', '张三', '男', '计算机科学', '2023'),
('20230002', '李四', '女', '软件工程', '2023');

-- 插入评分项
INSERT INTO evaluation_item (name, description, max_score) VALUES
('德育', '思想品德表现', 20.00),
('智育', '学习成绩', 50.00),
('体育', '体育锻炼', 15.00),
('美育', '文艺活动', 15.00);

-- 插入学生单项成绩
INSERT INTO student_score_detail (student_id, item_id, score) VALUES
(1, 1, 18.00), (1, 2, 45.00), (1, 3, 13.00), (1, 4, 14.00),
(2, 1, 19.00), (2, 2, 48.00), (2, 3, 14.00), (2, 4, 13.00);

-- 插入学生总成绩
INSERT INTO student_total_score (student_id, total_score) VALUES
(1, 90.00), (2, 94.00);

-- 插入申诉
INSERT INTO appeal (student_id, content, status) VALUES
(1, '总分有误，请核查', 'pending'),
(2, '体育成绩有误', 'pending');

