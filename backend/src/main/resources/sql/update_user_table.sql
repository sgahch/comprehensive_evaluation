-- 用户表字段扩展 - 添加缺失的用户信息字段
-- 执行时间: 2024-XX-XX
-- 描述: 为t_user表添加前端个人信息管理页面所需的字段

USE comprehensive_evaluation;

-- 添加用户扩展信息字段
ALTER TABLE t_user 
ADD COLUMN college VARCHAR(100) COMMENT '学院名称' AFTER college_id,
ADD COLUMN major VARCHAR(100) COMMENT '专业' AFTER college,
ADD COLUMN grade VARCHAR(50) COMMENT '年级' AFTER major,
ADD COLUMN class_name VARCHAR(100) COMMENT '班级名称' AFTER grade,
ADD COLUMN gender VARCHAR(10) COMMENT '性别(男/女)' AFTER class_name,
ADD COLUMN birth_date DATETIME COMMENT '出生日期' AFTER gender,
ADD COLUMN address VARCHAR(255) COMMENT '地址' AFTER birth_date,
ADD COLUMN avatar VARCHAR(500) COMMENT '头像URL' AFTER address,
ADD COLUMN email_verified BOOLEAN DEFAULT FALSE COMMENT '邮箱验证状态' AFTER email,
ADD COLUMN phone_verified BOOLEAN DEFAULT FALSE COMMENT '电话验证状态' AFTER phone;

-- 更新表注释
ALTER TABLE t_user COMMENT = '用户表-包含完整的个人信息字段';

-- 创建索引提升查询性能
CREATE INDEX idx_user_college ON t_user(college);
CREATE INDEX idx_user_major ON t_user(major);
CREATE INDEX idx_user_grade ON t_user(grade);
CREATE INDEX idx_user_gender ON t_user(gender);

-- 验证表结构
DESC t_user;

-- 示例数据更新（可选）
-- UPDATE t_user SET 
--   college = '信息工程学院',
--   major = '软件工程',
--   grade = '2024级',
--   class_name = '2402班',
--   gender = '男',
--   email_verified = FALSE,
--   phone_verified = FALSE
-- WHERE student_id = '2507240211';

COMMIT;