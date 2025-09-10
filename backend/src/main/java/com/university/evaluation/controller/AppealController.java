package com.university.evaluation.controller;

import com.university.evaluation.entity.Appeal;
import com.university.evaluation.service.AppealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/appeal")
@Tag(name = "申诉管理", description = "提供成绩申诉相关的API接口")
public class AppealController {

    @Autowired
    private AppealService appealService;

    @Operation(summary = "根据学生ID获取申诉列表", description = "查询指定学生的所有申诉记录")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getAppealsByStudentId(
            @Parameter(name = "studentId", description = "学生ID", required = true) 
            @PathVariable Long studentId) {
        List<Appeal> appeals = appealService.findByStudentId(studentId);
        return ResponseEntity.ok(appeals);
    }

    @Operation(summary = "根据状态获取申诉列表", description = "查询指定状态的所有申诉记录")
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getAppealsByStatus(
            @Parameter(name = "status", description = "申诉状态（pending、processing、approved、rejected）", required = true) 
            @PathVariable String status) {
        List<Appeal> appeals = appealService.findByStatus(status);
        return ResponseEntity.ok(appeals);
    }

    @Operation(summary = "根据成绩明细ID获取申诉", description = "查询与指定成绩明细相关的申诉记录")
    @GetMapping("/score-detail/{detailId}")
    public ResponseEntity<?> getAppealsByScoreDetailId(
            @Parameter(name = "detailId", description = "成绩明细ID", required = true) 
            @PathVariable Long detailId) {
        Appeal appeal = appealService.findByScoreDetailId(detailId);
        if (appeal != null) {
            return ResponseEntity.ok(appeal);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "提交申诉", description = "学生提交新的成绩申诉")
    @PostMapping
    public ResponseEntity<?> submitAppeal(
            @Parameter(name = "appeal", description = "申诉信息对象", required = true) 
            @RequestBody Appeal appeal) {
        Appeal submittedAppeal = appealService.submitAppeal(appeal);
        if (submittedAppeal != null) {
            return ResponseEntity.ok(submittedAppeal);
        }
        return ResponseEntity.badRequest().body("申诉提交失败");
    }

    @Operation(summary = "处理申诉", description = "管理员处理学生提交的申诉")
    @PutMapping("/{appealId}/process")
    public ResponseEntity<?> processAppeal(
            @Parameter(name = "appealId", description = "申诉ID", required = true) 
            @PathVariable Long appealId,
            @Parameter(name = "processInfo", description = "处理信息（包含状态、备注、新分数）", required = true) 
            @RequestBody Map<String, Object> processInfo) {
        String status = (String) processInfo.get("status");
        String remark = (String) processInfo.get("remark");
        Double newScore = processInfo.get("newScore") != null ? Double.parseDouble(processInfo.get("newScore").toString()) : null;
        
        boolean result = appealService.processAppeal(appealId, status, remark, newScore);
        if (result) {
            return ResponseEntity.ok("申诉处理成功");
        }
        return ResponseEntity.badRequest().body("申诉处理失败");
    }

    @Operation(summary = "获取待处理申诉数量", description = "统计当前待处理的申诉数量")
    @GetMapping("/pending/count")
    public ResponseEntity<?> countPendingAppeals() {
        Long count = appealService.countPendingAppeals();
        return ResponseEntity.ok(Map.of("count", count));
    }

    @Operation(summary = "分页获取申诉列表", description = "分页查询申诉列表，支持按状态和学生ID筛选")
    @GetMapping("/page")
    public ResponseEntity<?> getAppealsByPage(
            @Parameter(name = "page", description = "页码，默认为1", required = false) 
            @RequestParam(defaultValue = "1") Integer page,
            @Parameter(name = "pageSize", description = "每页数量，默认为10", required = false) 
            @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(name = "status", description = "申诉状态，可选", required = false) 
            @RequestParam(required = false) String status,
            @Parameter(name = "studentId", description = "学生ID，可选", required = false) 
            @RequestParam(required = false) Long studentId) {
        Map<String, Object> result = appealService.findByPage(page, pageSize, status, studentId);
        return ResponseEntity.ok(result);
    }

}