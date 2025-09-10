package com.university.evaluation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.evaluation.entity.StudentInfo;

import java.util.List;

public interface StudentInfoService extends IService<StudentInfo> {

    // 根据学号查询学生信息
    StudentInfo findByStudentId(String studentId);

    // 根据用户ID查询学生信息
    StudentInfo findByUserId(Long userId);

    // 批量导入学生信息
    List<StudentInfo> batchImport(org.springframework.web.multipart.MultipartFile file) throws Exception;

    // 根据班级ID查询学生列表
    List<StudentInfo> findByClassId(Long classId);

    // 根据专业ID查询学生列表
    List<StudentInfo> findByMajorId(Long majorId);

    // 根据院系ID查询学生列表
    List<StudentInfo> findByDepartmentId(Long departmentId);

    // 根据年级查询学生列表
    List<StudentInfo> findByGrade(String grade);

}