package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 学院信息表
 */
@Data
@TableName("t_college_info")
public class CollegeInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private String collegeId;     // 学院ID
    private String collegeName;   // 学院名称
    private String directorId;    // 负责人ID（辅导员ID）
    private LocalDateTime createTime;  // 创建时间
}
