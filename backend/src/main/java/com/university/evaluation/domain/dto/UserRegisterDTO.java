package com.university.evaluation.domain.dto;

import lombok.Data;

/**
 * 用户注册DTO
 * 用于封装用户注册时提交的数据
 */
@Data
public class UserRegisterDTO {
    private String studentId;
    private String password;


}

