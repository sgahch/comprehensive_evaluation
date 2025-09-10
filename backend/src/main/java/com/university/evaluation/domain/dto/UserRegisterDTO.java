package com.university.evaluation.domain.dto;

import lombok.Data;

@Data
public class UserRegisterDTO {
    private String username;
    private String password;
    // 可扩展：private String email; private String realName; 等
}

