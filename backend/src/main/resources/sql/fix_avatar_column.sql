-- 修复avatar字段长度不足的问题
-- 执行时间: 2025-09-13
-- 描述: 将t_user表的avatar字段长度从VARCHAR(500)增加到LONGTEXT，以支持Base64图片存储

USE comprehensive_evaluation;

-- 检查当前avatar字段定义
SELECT COLUMN_NAME, DATA_TYPE, CHARACTER_MAXIMUM_LENGTH 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_NAME = 't_user' AND COLUMN_NAME = 'avatar';

-- 修改avatar字段类型为LONGTEXT以支持大型Base64图片数据
ALTER TABLE t_user 
MODIFY COLUMN avatar LONGTEXT COMMENT '头像数据（支持Base64编码的图片）';

-- 验证修改结果
SELECT COLUMN_NAME, DATA_TYPE, CHARACTER_MAXIMUM_LENGTH 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_NAME = 't_user' AND COLUMN_NAME = 'avatar';

-- 提交更改
COMMIT;