package com.university.evaluation.domain.dto;

import lombok.Data;

@Data
public class UpdateUserDTO {
    private String realName;
    private String email;
    private String phone;
}

