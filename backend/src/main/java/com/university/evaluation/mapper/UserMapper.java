package com.university.evaluation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.evaluation.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    // 可以在这里添加自定义的SQL方法
    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

}