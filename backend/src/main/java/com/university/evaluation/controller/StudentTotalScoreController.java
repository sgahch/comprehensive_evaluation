package com.university.evaluation.controller;

import com.university.evaluation.entity.StudentTotalScore;
import com.university.evaluation.service.StudentTotalScoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/total-score")
@Tag(name = "学生总分管理", description = "提供学生综合测评总分相关的API接口")
public class StudentTotalScoreController {

    @Autowired
    private StudentTotalScoreService studentTotalScoreService;

    @Operation(summary = "根据学生ID和测评体系ID获取总分", description = "查询指定学生在特定测评体系下的总分信息")
    @GetMapping
    public ResponseEntity<?> getTotalScoreByStudentAndSystem(
            @Parameter(name = "studentId", description = "学生ID", required = true) 
            @RequestParam Long studentId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @RequestParam Long systemId) {
        StudentTotalScore totalScore = studentTotalScoreService.findByStudentIdAndSystemId(studentId, systemId);
        if (totalScore != null) {
            return ResponseEntity.ok(totalScore);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "根据测评体系ID获取所有学生总分", description = "查询指定测评体系下所有学生的总分信息")
    @GetMapping("/system/{systemId}")
    public ResponseEntity<?> getTotalScoresBySystem(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<StudentTotalScore> totalScores = studentTotalScoreService.findBySystemId(systemId);
        return ResponseEntity.ok(totalScores);
    }

    @Operation(summary = "根据班级ID和测评体系ID获取学生总分", description = "查询指定班级在特定测评体系下所有学生的总分信息")
    @GetMapping("/class/{classId}/system/{systemId}")
    public ResponseEntity<?> getTotalScoresByClassAndSystem(
            @Parameter(name = "classId", description = "班级ID", required = true) 
            @PathVariable Long classId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<StudentTotalScore> totalScores = studentTotalScoreService.findByClassIdAndSystemId(classId, systemId);
        return ResponseEntity.ok(totalScores);
    }

    @Operation(summary = "根据专业ID和测评体系ID获取学生总分", description = "查询指定专业在特定测评体系下所有学生的总分信息")
    @GetMapping("/major/{majorId}/system/{systemId}")
    public ResponseEntity<?> getTotalScoresByMajorAndSystem(
            @Parameter(name = "majorId", description = "专业ID", required = true) 
            @PathVariable Long majorId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<StudentTotalScore> totalScores = studentTotalScoreService.findByMajorIdAndSystemId(majorId, systemId);
        return ResponseEntity.ok(totalScores);
    }

    @Operation(summary = "根据院系ID和测评体系ID获取学生总分", description = "查询指定院系在特定测评体系下所有学生的总分信息")
    @GetMapping("/department/{departmentId}/system/{systemId}")
    public ResponseEntity<?> getTotalScoresByDepartmentAndSystem(
            @Parameter(name = "departmentId", description = "院系ID", required = true) 
            @PathVariable Long departmentId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<StudentTotalScore> totalScores = studentTotalScoreService.findByDepartmentIdAndSystemId(departmentId, systemId);
        return ResponseEntity.ok(totalScores);
    }

    @Operation(summary = "计算所有学生总分", description = "计算指定测评体系下所有学生的总分")
    @PostMapping("/calculate-all")
    public ResponseEntity<?> calculateAllScores(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @RequestParam Long systemId) {
        boolean result = studentTotalScoreService.calculateAllScores(systemId);
        if (result) {
            return ResponseEntity.ok("所有学生总分计算成功");
        }
        return ResponseEntity.badRequest().body("计算失败");
    }

    @Operation(summary = "计算单个学生总分", description = "计算指定学生在特定测评体系下的总分")
    @PostMapping("/calculate-student")
    public ResponseEntity<?> calculateStudentScore(
            @Parameter(name = "studentId", description = "学生ID", required = true) 
            @RequestParam Long studentId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @RequestParam Long systemId) {
        boolean result = studentTotalScoreService.calculateStudentScore(studentId, systemId);
        if (result) {
            return ResponseEntity.ok("学生总分计算成功");
        }
        return ResponseEntity.badRequest().body("计算失败");
    }

    @Operation(summary = "更新排名", description = "更新指定测评体系下所有学生的排名")
    @PutMapping("/{systemId}/update-ranking")
    public ResponseEntity<?> updateRanking(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        boolean result = studentTotalScoreService.updateRanking(systemId);
        if (result) {
            return ResponseEntity.ok("排名更新成功");
        }
        return ResponseEntity.badRequest().body("排名更新失败");
    }

    @Operation(summary = "发布成绩", description = "发布指定测评体系下的学生成绩")
    @PutMapping("/{systemId}/publish")
    public ResponseEntity<?> publishScores(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        boolean result = studentTotalScoreService.publishScores(systemId);
        if (result) {
            return ResponseEntity.ok("成绩发布成功");
        }
        return ResponseEntity.badRequest().body("成绩发布失败");
    }

    @Operation(summary = "撤回成绩", description = "撤回已发布的指定测评体系下的学生成绩")
    @PutMapping("/{systemId}/withdraw")
    public ResponseEntity<?> withdrawScores(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        boolean result = studentTotalScoreService.withdrawScores(systemId);
        if (result) {
            return ResponseEntity.ok("成绩撤回成功");
        }
        return ResponseEntity.badRequest().body("成绩撤回失败");
    }

    @Operation(summary = "获取成绩统计信息", description = "获取指定测评体系下的成绩统计数据")
    @GetMapping("/{systemId}/statistics")
    public ResponseEntity<?> getScoreStatistics(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        Map<String, Object> statistics = studentTotalScoreService.getScoreStatistics(systemId);
        return ResponseEntity.ok(statistics);
    }

}