package com.university.evaluation.controller;

import com.university.evaluation.entity.EvaluationSystem;
import com.university.evaluation.service.EvaluationSystemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/evaluation-system")
@Tag(name = "测评体系管理", description = "提供测评体系相关的API接口")
public class EvaluationSystemController {

    @Autowired
    private EvaluationSystemService evaluationSystemService;

    @Operation(summary = "获取当前生效的测评体系", description = "查询当前正在使用的测评体系")
    @GetMapping("/current")
    public ResponseEntity<?> getCurrentSystem() {
        EvaluationSystem system = evaluationSystemService.getCurrentSystem();
        if (system != null) {
            return ResponseEntity.ok(system);
        }
        return ResponseEntity.status(404).body("当前没有生效的测评体系");
    }

    @Operation(summary = "根据学年和学期获取测评体系", description = "查询指定学年和学期的测评体系")
    @GetMapping
    public ResponseEntity<?> getSystemByAcademicYearAndSemester(
            @Parameter(name = "academicYear", description = "学年，格式如2023-2024", required = true) 
            @RequestParam String academicYear,
            @Parameter(name = "semester", description = "学期，1表示第一学期，2表示第二学期", required = true) 
            @RequestParam Integer semester) {
        EvaluationSystem system = evaluationSystemService.findByAcademicYearAndSemester(academicYear, semester);
        if (system != null) {
            return ResponseEntity.ok(system);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "获取所有测评体系", description = "分页查询所有的测评体系")
    @GetMapping("/all")
    public ResponseEntity<?> getAllSystems(
            @Parameter(name = "pageNum", description = "页码，从1开始", required = true) 
            @RequestParam int pageNum,
            @Parameter(name = "pageSize", description = "每页数量", required = true) 
            @RequestParam int pageSize) {
        List<EvaluationSystem> systems = evaluationSystemService.findAll(pageNum, pageSize);
        return ResponseEntity.ok(systems);
    }

    @Operation(summary = "启用测评体系", description = "将指定的测评体系设置为当前生效的体系")
    @PutMapping("/{systemId}/enable")
    public ResponseEntity<?> enableSystem(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        boolean result = evaluationSystemService.enableSystem(systemId);
        if (result) {
            return ResponseEntity.ok("测评体系启用成功");
        }
        return ResponseEntity.badRequest().body("测评体系启用失败");
    }

    @Operation(summary = "关闭测评体系", description = "关闭指定的测评体系")
    @PutMapping("/{systemId}/close")
    public ResponseEntity<?> closeSystem(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        boolean result = evaluationSystemService.closeSystem(systemId);
        if (result) {
            return ResponseEntity.ok("测评体系关闭成功");
        }
        return ResponseEntity.badRequest().body("测评体系关闭失败");
    }

    @Operation(summary = "添加测评体系", description = "创建新的测评体系")
    @PostMapping
    public ResponseEntity<?> addSystem(
            @Parameter(name = "system", description = "测评体系信息", required = true) 
            @RequestBody EvaluationSystem system) {
        boolean saved = evaluationSystemService.save(system);
        if (saved) {
            return ResponseEntity.ok(system);
        }
        return ResponseEntity.badRequest().body("添加测评体系失败");
    }

    @Operation(summary = "更新测评体系", description = "更新指定ID的测评体系信息")
    @PutMapping("/{systemId}")
    public ResponseEntity<?> updateSystem(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId,
            @Parameter(name = "system", description = "更新后的测评体系信息", required = true) 
            @RequestBody EvaluationSystem system) {
        system.setId(systemId);
        boolean updated = evaluationSystemService.updateById(system);
        if (updated) {
            return ResponseEntity.ok(system);
        }
        return ResponseEntity.badRequest().body("更新测评体系失败");
    }

}