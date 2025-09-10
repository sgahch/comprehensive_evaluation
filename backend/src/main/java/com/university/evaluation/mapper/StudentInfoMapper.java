package com.university.evaluation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.evaluation.entity.StudentInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentInfoMapper extends BaseMapper<StudentInfo> {

    // 可以在这里添加自定义的SQL方法
    StudentInfo findByStudentId(String studentId);
    StudentInfo findByUserId(Long userId);

}