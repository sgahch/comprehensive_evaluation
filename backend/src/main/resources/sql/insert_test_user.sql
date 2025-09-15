-- 插入测试用户数据
INSERT IGNORE INTO t_user (id, username, password, role_id, real_name, email, status, student_id, college, major, grade, className, avatar) VALUES
(99, 'Ynchen', '$2a$10$X7egFyMARHJCBmvVcfIp4.5wiKNx3ZNBKe4CCL7fMxp8rm9HXzvvK', 2, 'Ynchen', 'student@university.dev', 1, '2507240211', '信息工程学院', '软件工程', '2024', '计算机科学与技术2021-1班', 'http://192.168.182.128:9000/blog/user/avatar/41f86646-eeb2-4ec5-a469-ee591cca7b16.jpg');

-- 确保角色数据正确
UPDATE t_role SET role_key = 'student' WHERE id = 2;
UPDATE t_role SET role_key = 'admin' WHERE id = 1;
UPDATE t_role SET role_key = 'teacher' WHERE id = 3;