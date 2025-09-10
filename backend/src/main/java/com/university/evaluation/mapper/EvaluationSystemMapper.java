package com.university.evaluation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.evaluation.entity.EvaluationSystem;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EvaluationSystemMapper extends BaseMapper<EvaluationSystem> {

    // 可以在这里添加自定义的SQL方法
    EvaluationSystem findCurrentSystem();

}