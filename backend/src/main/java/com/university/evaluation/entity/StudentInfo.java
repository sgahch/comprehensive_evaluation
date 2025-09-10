package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@TableName("t_student_info")
public class StudentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;     // 关联用户表
    private String studentId; // 学号
    private String name;     // 姓名
    private String gender;   // 性别
    private Long classId;    // 班级ID
    private Long majorId;    // 专业ID
    private Long departmentId; // 院系ID
    private String grade;    // 年级
    private LocalDate enrollmentDate; // 入学日期
    private String politicalStatus; // 政治面貌
    private String dormitory; // 宿舍
    private String homeAddress; // 家庭地址
    private String emergencyContact; // 紧急联系人
    private String emergencyPhone; // 紧急联系电话

}