package com.university.evaluation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.evaluation.entity.StudentTotalScore;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentTotalScoreMapper extends BaseMapper<StudentTotalScore> {

    // 可以在这里添加自定义的SQL方法
    List<StudentTotalScore> findBySystemId(Long systemId);
    StudentTotalScore findByStudentIdAndSystemId(Long studentId, Long systemId);
    List<StudentTotalScore> findByClassIdAndSystemId(Long classId, Long systemId);
    List<StudentTotalScore> findByMajorIdAndSystemId(Long majorId, Long systemId);
    List<StudentTotalScore> findByDepartmentIdAndSystemId(Long departmentId, Long systemId);

}