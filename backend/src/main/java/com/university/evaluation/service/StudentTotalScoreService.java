package com.university.evaluation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.evaluation.entity.StudentTotalScore;

import java.util.List;
import java.util.Map;

public interface StudentTotalScoreService extends IService<StudentTotalScore> {

    // 根据学生ID和测评体系ID查询总分
    StudentTotalScore findByStudentIdAndSystemId(Long studentId, Long systemId);

    // 根据测评体系ID查询所有学生总分
    List<StudentTotalScore> findBySystemId(Long systemId);

    // 根据班级ID和测评体系ID查询学生总分
    List<StudentTotalScore> findByClassIdAndSystemId(Long classId, Long systemId);

    // 根据专业ID和测评体系ID查询学生总分
    List<StudentTotalScore> findByMajorIdAndSystemId(Long majorId, Long systemId);

    // 根据院系ID和测评体系ID查询学生总分
    List<StudentTotalScore> findByDepartmentIdAndSystemId(Long departmentId, Long systemId);

    // 一键计算指定测评体系的所有学生总分
    boolean calculateAllScores(Long systemId);

    // 计算单个学生的总分
    boolean calculateStudentScore(Long studentId, Long systemId);

    // 更新学生排名
    boolean updateRanking(Long systemId);

    // 发布成绩
    boolean publishScores(Long systemId);

    // 撤回成绩
    boolean withdrawScores(Long systemId);

    // 获取成绩统计数据
    Map<String, Object> getScoreStatistics(Long systemId);

}