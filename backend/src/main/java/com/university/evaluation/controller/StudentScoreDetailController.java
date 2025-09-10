package com.university.evaluation.controller;

import com.university.evaluation.entity.StudentScoreDetail;
import com.university.evaluation.service.StudentScoreDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student-score")
@Tag(name = "学生成绩明细管理", description = "提供学生成绩明细相关的API接口")
public class StudentScoreDetailController {

    @Autowired
    private StudentScoreDetailService studentScoreDetailService;

    @Operation(summary = "根据学生ID和测评体系ID获取成绩明细", description = "查询指定学生在特定测评体系下的所有成绩明细")
    @GetMapping
    public ResponseEntity<?> getScoreDetailsByStudentAndSystem(
            @Parameter(name = "studentId", description = "学生ID", required = true) 
            @RequestParam Long studentId,
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @RequestParam Long systemId) {
        List<StudentScoreDetail> scoreDetails = studentScoreDetailService.findByStudentIdAndSystemId(studentId, systemId);
        return ResponseEntity.ok(scoreDetails);
    }

    @Operation(summary = "根据测评体系ID和状态获取成绩明细", description = "查询指定测评体系下特定状态的成绩明细")
    @GetMapping("/system/{systemId}")
    public ResponseEntity<?> getScoreDetailsBySystemAndStatus(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId,
            @Parameter(name = "status", description = "成绩状态，0表示待提交，1表示待审核，2表示已通过，3表示已驳回", required = false) 
            @RequestParam(required = false) String status) {
        Integer statusInt = null;
        if (status != null) {
            try {
                statusInt = Integer.parseInt(status);
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest().body("status参数格式错误");
            }
        }
        List<StudentScoreDetail> scoreDetails = studentScoreDetailService.findBySystemIdAndStatus(systemId, statusInt);
        return ResponseEntity.ok(scoreDetails);
    }

    @Operation(summary = "提交成绩", description = "提交学生的测评项目成绩")
    @PostMapping("/submit")
    public ResponseEntity<?> submitScore(
            @Parameter(name = "scoreDetail", description = "成绩明细信息", required = true) 
            @RequestBody StudentScoreDetail scoreDetail) {
        boolean result = studentScoreDetailService.submitScore(scoreDetail);
        if (result) {
            return ResponseEntity.ok("成绩提交成功");
        }
        return ResponseEntity.badRequest().body("成绩提交失败");
    }

    @Operation(summary = "审核成绩", description = "审核学生提交的成绩")
    @PutMapping("/{detailId}/audit")
    public ResponseEntity<?> auditScore(
            @Parameter(name = "detailId", description = "成绩明细ID", required = true) 
            @PathVariable Long detailId,
            @Parameter(name = "auditInfo", description = "审核信息，包含status(状态)和remark(备注)", required = true) 
            @RequestBody Map<String, Object> auditInfo) {
        String statusStr = (String) auditInfo.get("status");
        String remark = (String) auditInfo.get("remark");
        Integer status = null;
        if (statusStr != null) {
            try {
                status = Integer.parseInt(statusStr);
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest().body("status参数格式错误");
            }
        }
        // auditorId 可根据实际需求获取，这里传 null
        boolean result = studentScoreDetailService.auditScore(detailId, status, remark, null);
        if (result) {
            return ResponseEntity.ok("成绩审核成功");
        }
        return ResponseEntity.badRequest().body("成绩审核失败");
    }

    @Operation(summary = "批量导入成绩", description = "通过Excel文件批量导入学生成绩")
    @PostMapping("/batch-import")
    public ResponseEntity<?> batchImport(
            @Parameter(name = "file", description = "包含成绩信息的Excel文件", required = true) 
            @RequestParam("file") MultipartFile file) {
        try {
            List<StudentScoreDetail> importedScores = studentScoreDetailService.batchImport(file);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "导入成功",
                    "count", importedScores.size()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @Operation(summary = "更新成绩", description = "更新指定成绩明细的分数")
    @PutMapping("/{detailId}")
    public ResponseEntity<?> updateScore(
            @Parameter(name = "detailId", description = "成绩明细ID", required = true) 
            @PathVariable Long detailId,
            @Parameter(name = "scoreInfo", description = "分数信息，包含score字段", required = true) 
            @RequestBody Map<String, Double> scoreInfo) {
        Double score = scoreInfo.get("score");
        java.math.BigDecimal scoreDecimal = score != null ? java.math.BigDecimal.valueOf(score) : null;
        // evidenceUrl 可根据实际需求获取，这里传 null
        boolean result = studentScoreDetailService.updateScore(detailId, scoreDecimal, null);
        if (result) {
            return ResponseEntity.ok("成绩更新成功");
        }
        return ResponseEntity.badRequest().body("成绩更新失败");
    }

    @Operation(summary = "获取待审核成绩数量", description = "统计指定测评体系下待审核的成绩数量")
    @GetMapping("/pending-audit/count")
    public ResponseEntity<?> countPendingAudit(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @RequestParam Long systemId) {
        int count = studentScoreDetailService.countPendingAudit(systemId);
        return ResponseEntity.ok(Map.of("count", count));
    }

    @Operation(summary = "根据项目ID获取成绩明细", description = "查询指定测评项目下的所有学生成绩明细")
    @GetMapping("/item/{itemId}")
    public ResponseEntity<?> getScoreDetailsByItemId(
            @Parameter(name = "itemId", description = "测评项目ID", required = true) 
            @PathVariable Long itemId) {
        List<StudentScoreDetail> scoreDetails = studentScoreDetailService.findByItemId(itemId);
        return ResponseEntity.ok(scoreDetails);
    }

}