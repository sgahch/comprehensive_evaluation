-- 修改avatar字段类型为VARCHAR(500)，足够存储URL
-- 如果之前的字段类型是LONGTEXT，现在改为更合适的VARCHAR

-- 检查当前字段类型
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    CHARACTER_MAXIMUM_LENGTH,
    IS_NULLABLE
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'comprehensive_evaluation'
  AND TABLE_NAME = 't_user'
  AND COLUMN_NAME = 'avatar';

-- 修改avatar字段为VARCHAR(500)，足够存储URL
ALTER TABLE t_user 
MODIFY COLUMN avatar VARCHAR(500) COMMENT '头像URL';

-- 验证修改后的字段类型
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    CHARACTER_MAXIMUM_LENGTH,
    IS_NULLABLE,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'comprehensive_evaluation'
  AND TABLE_NAME = 't_user'
  AND COLUMN_NAME = 'avatar';

-- 如果有Base64数据需要清理，可以执行以下语句（可选）
-- UPDATE t_user SET avatar = NULL WHERE avatar LIKE 'data:image%';