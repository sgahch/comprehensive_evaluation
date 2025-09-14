-- 检查并修复avatar字段长度问题
-- 执行时间: 2025-09-14
-- 描述: 确保t_user表的avatar字段能够存储大型Base64图片数据

USE comprehensive_evaluation;

-- 检查当前avatar字段的定义
SELECT 
    COLUMN_NAME, 
    DATA_TYPE, 
    IS_NULLABLE,
    COLUMN_DEFAULT,
    CHARACTER_MAXIMUM_LENGTH,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'comprehensive_evaluation' 
  AND TABLE_NAME = 't_user' 
  AND COLUMN_NAME = 'avatar';

-- 如果字段不是LONGTEXT，则修改为LONGTEXT
-- 这可以存储最大4GB的数据，足够任何Base64图片
ALTER TABLE t_user 
MODIFY COLUMN avatar LONGTEXT COMMENT '头像数据（支持Base64编码的图片，最大4GB）';

-- 再次检查修改结果
SELECT 
    COLUMN_NAME, 
    DATA_TYPE, 
    IS_NULLABLE,
    COLUMN_DEFAULT,
    CHARACTER_MAXIMUM_LENGTH,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'comprehensive_evaluation' 
  AND TABLE_NAME = 't_user' 
  AND COLUMN_NAME = 'avatar';

-- 提交更改
COMMIT;

-- 显示成功信息
SELECT 'Avatar字段已成功修改为LONGTEXT类型，可以存储大型Base64图片数据' AS result;