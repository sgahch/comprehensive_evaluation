package com.university.evaluation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.evaluation.entity.StudentTotalScore;
import org.apache.ibatis.annotations.Mapper;



@Mapper
public interface StudentTotalScoreMapper extends BaseMapper<StudentTotalScore> {
    // 使用MyBatis Plus的BaseMapper提供的基础方法
    // 自定义查询通过Service层的QueryWrapper实现
}