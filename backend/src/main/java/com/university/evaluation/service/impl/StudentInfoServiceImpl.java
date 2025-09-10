package com.university.evaluation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.evaluation.entity.StudentInfo;
import com.university.evaluation.mapper.StudentInfoMapper;
import com.university.evaluation.service.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentInfoServiceImpl extends ServiceImpl<StudentInfoMapper, StudentInfo> implements StudentInfoService {

    @Autowired
    private StudentInfoMapper studentInfoMapper;

    @Override
    public StudentInfo findByStudentId(String studentId) {
        return studentInfoMapper.findByStudentId(studentId);
    }

    @Override
    public StudentInfo findByUserId(Long userId) {
        return studentInfoMapper.findByUserId(userId);
    }

    @Override
    public List<StudentInfo> batchImport(org.springframework.web.multipart.MultipartFile file) throws Exception {
        // TODO: 实现文件解析逻辑，返回导入的学生列表
        // 这里暂时返回空列表，保证编译通过
        return java.util.Collections.emptyList();
    }

    @Override
    public List<StudentInfo> findByClassId(Long classId) {
        QueryWrapper<StudentInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("class_id", classId);
        return list(wrapper);
    }

    @Override
    public List<StudentInfo> findByMajorId(Long majorId) {
        QueryWrapper<StudentInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("major_id", majorId);
        return list(wrapper);
    }

    @Override
    public List<StudentInfo> findByDepartmentId(Long departmentId) {
        QueryWrapper<StudentInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("department_id", departmentId);
        return list(wrapper);
    }

    @Override
    public List<StudentInfo> findByGrade(String grade) {
        QueryWrapper<StudentInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("grade", grade);
        return list(wrapper);
    }

}