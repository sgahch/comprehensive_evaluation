package com.university.evaluation.domain.dto;

import lombok.Data;
/**
 * 学生信息传输对象
 */
@Data
public class StudentInfoDTO {
    private String studentId;
    private String username;
    private String realName;
    private String department;
    private String major;
    private int year;
    private String email;
    private String phone;


}
