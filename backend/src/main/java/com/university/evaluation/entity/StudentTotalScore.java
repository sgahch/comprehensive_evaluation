package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_student_total_score")
public class StudentTotalScore implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long studentId;   // 学生ID
    private Long systemId;    // 关联测评体系主表
    private BigDecimal totalScore; // 总分
    private Integer ranking;  // 排名
    private Integer classRanking; // 班级内排名
    private Integer majorRanking; // 专业内排名
    private Integer departmentRanking; // 院系内排名
    private BigDecimal moralScore; // 德育得分
    private BigDecimal intellectualScore; // 智育得分
    private BigDecimal physicalScore; // 体育得分
    private BigDecimal aestheticScore; // 美育得分
    private BigDecimal laborScore; // 劳育得分
    private Integer status;   // 状态：0-未发布，1-已发布
    private LocalDateTime calculateTime; // 计算时间
    private LocalDateTime publishTime; // 发布时间

}