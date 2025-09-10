package com.university.evaluation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.evaluation.entity.EvaluationItem;
import com.university.evaluation.entity.StudentScoreDetail;
import com.university.evaluation.entity.StudentTotalScore;
import com.university.evaluation.mapper.StudentTotalScoreMapper;
import com.university.evaluation.service.EvaluationItemService;
import com.university.evaluation.service.StudentScoreDetailService;
import com.university.evaluation.service.StudentTotalScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentTotalScoreServiceImpl extends ServiceImpl<StudentTotalScoreMapper, StudentTotalScore> implements StudentTotalScoreService {

    @Autowired
    private StudentTotalScoreMapper studentTotalScoreMapper;

    @Autowired
    private StudentScoreDetailService studentScoreDetailService;

    @Autowired
    private EvaluationItemService evaluationItemService;

    @Override
    public StudentTotalScore findByStudentIdAndSystemId(Long studentId, Long systemId) {
        return studentTotalScoreMapper.findByStudentIdAndSystemId(studentId, systemId);
    }

    @Override
    public List<StudentTotalScore> findBySystemId(Long systemId) {
        return studentTotalScoreMapper.findBySystemId(systemId);
    }

    @Override
    public List<StudentTotalScore> findByClassIdAndSystemId(Long classId, Long systemId) {
        return studentTotalScoreMapper.findByClassIdAndSystemId(classId, systemId);
    }

    @Override
    public List<StudentTotalScore> findByMajorIdAndSystemId(Long majorId, Long systemId) {
        return studentTotalScoreMapper.findByMajorIdAndSystemId(majorId, systemId);
    }

    @Override
    public List<StudentTotalScore> findByDepartmentIdAndSystemId(Long departmentId, Long systemId) {
        return studentTotalScoreMapper.findByDepartmentIdAndSystemId(departmentId, systemId);
    }

    @Override
    public boolean calculateAllScores(Long systemId) {
        // 这里应该先获取所有学生列表，然后为每个学生计算总分
        // 为了简化示例，假设我们已经有了学生列表
        // 实际实现时需要查询所有相关学生
        List<StudentTotalScore> scoreList = new ArrayList<>();
        
        // 示例：假设我们有学生ID 1到100
        for (long i = 1; i <= 100; i++) {
            boolean success = calculateStudentScore(i, systemId);
            if (success) {
                StudentTotalScore score = findByStudentIdAndSystemId(i, systemId);
                if (score != null) {
                    scoreList.add(score);
                }
            }
        }
        
        // 保存所有学生的总分
        boolean result = saveBatch(scoreList);
        
        // 更新排名
        if (result) {
            updateRanking(systemId);
        }
        
        return result;
    }

    @Override
    public boolean calculateStudentScore(Long studentId, Long systemId) {
        // 查询学生的所有成绩明细
        List<StudentScoreDetail> scoreDetails = studentScoreDetailService.findByStudentIdAndSystemId(studentId, systemId);
        if (scoreDetails == null || scoreDetails.isEmpty()) {
            return false;
        }
        // 查询测评项目（模块）
        List<EvaluationItem> modules = evaluationItemService.findModulesBySystemId(systemId);
        // 计算各模块得分和总分
        java.math.BigDecimal totalScore = java.math.BigDecimal.ZERO;
        java.util.Map<Long, java.math.BigDecimal> moduleScores = new java.util.HashMap<>();
        // 初始化各模块得分为0
        for (EvaluationItem module : modules) {
            moduleScores.put(module.getId(), java.math.BigDecimal.ZERO);
        }
        // 统计各模块得分
        for (StudentScoreDetail detail : scoreDetails) {
            Long moduleId = detail.getItemId();
            java.math.BigDecimal score = detail.getScore();
            moduleScores.put(moduleId, moduleScores.getOrDefault(moduleId, java.math.BigDecimal.ZERO).add(score));
        }
        // 计算总分
        for (java.math.BigDecimal moduleScore : moduleScores.values()) {
            totalScore = totalScore.add(moduleScore);
        }
        // 保存或更新总分
        StudentTotalScore totalScoreEntity = findByStudentIdAndSystemId(studentId, systemId);
        if (totalScoreEntity == null) {
            totalScoreEntity = new StudentTotalScore();
            totalScoreEntity.setStudentId(studentId);
            totalScoreEntity.setSystemId(systemId);
        }
        totalScoreEntity.setTotalScore(totalScore);
        boolean saved = saveOrUpdate(totalScoreEntity);
        return saved;
    }

    @Override
    public boolean updateRanking(Long systemId) {
        // 查询所有学生的总分
        List<StudentTotalScore> allScores = findBySystemId(systemId);
        
        // 按总分降序排序
        allScores.sort((s1, s2) -> s2.getTotalScore().compareTo(s1.getTotalScore()));
        
        // 更新排名
        int rank = 1;
        for (int i = 0; i < allScores.size(); i++) {
            StudentTotalScore score = allScores.get(i);
            if (i > 0 && score.getTotalScore().compareTo(allScores.get(i-1).getTotalScore()) < 0) {
                rank = i + 1;
            }
            score.setRanking(rank);
            // 这里还可以计算班级、专业、院系内的排名
        }
        
        return updateBatchById(allScores);
    }

    @Override
    public boolean publishScores(Long systemId) {
        QueryWrapper<StudentTotalScore> wrapper = new QueryWrapper<>();
        wrapper.eq("system_id", systemId);
        List<StudentTotalScore> scores = list(wrapper);
        
        for (StudentTotalScore score : scores) {
            score.setStatus(1); // 1表示已发布
            score.setPublishTime(LocalDateTime.now());
        }
        
        return updateBatchById(scores);
    }

    @Override
    public boolean withdrawScores(Long systemId) {
        QueryWrapper<StudentTotalScore> wrapper = new QueryWrapper<>();
        wrapper.eq("system_id", systemId);
        List<StudentTotalScore> scores = list(wrapper);
        
        for (StudentTotalScore score : scores) {
            score.setStatus(0); // 0表示未发布
            score.setPublishTime(null);
        }
        
        return updateBatchById(scores);
    }

    @Override
    public Map<String, Object> getScoreStatistics(Long systemId) {
        Map<String, Object> statistics = new HashMap<>();
        
        List<StudentTotalScore> scores = findBySystemId(systemId);
        if (scores.isEmpty()) {
            return statistics;
        }
        
        // 计算平均分
        BigDecimal avgScore = scores.stream()
                .map(StudentTotalScore::getTotalScore)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(scores.size()), 2, RoundingMode.HALF_UP);
        statistics.put("avgScore", avgScore);
        
        // 计算最高分和最低分
        Optional<StudentTotalScore> maxScoreOpt = scores.stream().max(Comparator.comparing(StudentTotalScore::getTotalScore));
        Optional<StudentTotalScore> minScoreOpt = scores.stream().min(Comparator.comparing(StudentTotalScore::getTotalScore));
        statistics.put("maxScore", maxScoreOpt.map(StudentTotalScore::getTotalScore).orElse(BigDecimal.ZERO));
        statistics.put("minScore", minScoreOpt.map(StudentTotalScore::getTotalScore).orElse(BigDecimal.ZERO));
        
        // 计算各分数段人数
        Map<String, Integer> scoreDistribution = new LinkedHashMap<>();
        scoreDistribution.put("90-100", 0);
        scoreDistribution.put("80-89", 0);
        scoreDistribution.put("70-79", 0);
        scoreDistribution.put("60-69", 0);
        scoreDistribution.put("60以下", 0);
        
        for (StudentTotalScore score : scores) {
            BigDecimal totalScore = score.getTotalScore();
            if (totalScore.compareTo(BigDecimal.valueOf(90)) >= 0) {
                scoreDistribution.put("90-100", scoreDistribution.get("90-100") + 1);
            } else if (totalScore.compareTo(BigDecimal.valueOf(80)) >= 0) {
                scoreDistribution.put("80-89", scoreDistribution.get("80-89") + 1);
            } else if (totalScore.compareTo(BigDecimal.valueOf(70)) >= 0) {
                scoreDistribution.put("70-79", scoreDistribution.get("70-79") + 1);
            } else if (totalScore.compareTo(BigDecimal.valueOf(60)) >= 0) {
                scoreDistribution.put("60-69", scoreDistribution.get("60-69") + 1);
            } else {
                scoreDistribution.put("60以下", scoreDistribution.get("60以下") + 1);
            }
        }
        
        statistics.put("scoreDistribution", scoreDistribution);
        
        return statistics;
    }

}