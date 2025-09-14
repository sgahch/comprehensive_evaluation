package com.university.evaluation.domain.dto;

import lombok.Data;
/**
 * 评估DTO
 * 用于封装评估相关的数据
 */
@Data
public class EvaluationDTO {
    private Long id;
    private Long evaluatorId; // 评估者ID
    private Long evaluateeId; // 被评估者ID
    private int score; // 评分
    private String comments; // 评语
}
