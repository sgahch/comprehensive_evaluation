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

    private Long studentId;           // 学生ID
    private Long systemId;            // 测评体系ID
    private Long itemId;              // 测评项目ID
    private BigDecimal score;         // 得分
    private String evidenceUrl;       // 证明材料URL
    private String description;       // 申请说明
    private Integer status;           // 状态：0-待提交，1-待审核，2-已通过，3-已驳回
    private String auditComment;      // 审核意见
    private Long auditBy;             // 审核人ID
    private LocalDateTime submitTime; // 提交时间
    private LocalDateTime auditTime;  // 审核时间
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间

}
