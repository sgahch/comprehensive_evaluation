package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_student_score_detail")
public class StudentScoreDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long studentId;   // 学生ID
    private Long itemId;      // 关联测评项目表
    private Long systemId;    // 关联测评体系主表
    private BigDecimal score; // 得分
    private String evidenceUrl; // 证明材料链接
    private String evidenceName; // 证明材料名称
    private Integer status;   // 审核状态：0-待审核，1-已通过，2-已驳回
    private String auditComment; // 审核意见
    private Long createBy;    // 创建人（学生ID）
    private Long auditBy;     // 审核人（管理员ID）
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime auditTime;  // 审核时间
    private LocalDateTime updateTime; // 更新时间

 }