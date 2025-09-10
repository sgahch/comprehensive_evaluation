package com.university.evaluation.controller;

import com.university.evaluation.entity.EvaluationItem;
import com.university.evaluation.service.EvaluationItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/evaluation-item")
@Tag(name = "测评项目管理", description = "提供测评项目相关的API接口")
public class EvaluationItemController {

    @Autowired
    private EvaluationItemService evaluationItemService;

    @Operation(summary = "根据测评体系ID获取所有测评项目", description = "查询指定测评体系下的所有测评项目")
    @GetMapping("/system/{systemId}")
    public ResponseEntity<?> getItemsBySystemId(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<EvaluationItem> items = evaluationItemService.findBySystemId(systemId);
        return ResponseEntity.ok(items);
    }

    @Operation(summary = "根据测评体系ID获取模块列表", description = "查询指定测评体系下的所有模块")
    @GetMapping("/modules/system/{systemId}")
    public ResponseEntity<?> getModulesBySystemId(
            @Parameter(name = "systemId", description = "测评体系ID", required = true) 
            @PathVariable Long systemId) {
        List<EvaluationItem> modules = evaluationItemService.findModulesBySystemId(systemId);
        return ResponseEntity.ok(modules);
    }

    @Operation(summary = "根据父级ID获取子项目", description = "查询指定父级项目下的所有子项目")
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<?> getItemsByParentId(
            @Parameter(name = "parentId", description = "父级项目ID", required = true) 
            @PathVariable Long parentId) {
        List<EvaluationItem> items = evaluationItemService.findItemsByParentId(parentId);
        return ResponseEntity.ok(items);
    }

    @Operation(summary = "设置项目权重", description = "设置测评项目的权重")
    @PutMapping("/{itemId}/weight")
    public ResponseEntity<?> setItemWeight(
            @Parameter(name = "itemId", description = "测评项目ID", required = true) 
            @PathVariable Long itemId,
            @Parameter(name = "weight", description = "项目权重值", required = true) 
            @RequestParam Double weight) {
        java.math.BigDecimal weightDecimal = java.math.BigDecimal.valueOf(weight);
        boolean result = evaluationItemService.setItemWeight(itemId, weightDecimal);
        if (result) {
            return ResponseEntity.ok("权重设置成功");
        }
        return ResponseEntity.badRequest().body("权重设置失败");
    }

    @Operation(summary = "更新评分规则", description = "更新测评项目的评分规则")
    @PutMapping("/{itemId}/score-rule")
    public ResponseEntity<?> updateScoreRule(
            @Parameter(name = "itemId", description = "测评项目ID", required = true) 
            @PathVariable Long itemId,
            @Parameter(name = "ruleInfo", description = "评分规则信息", required = true) 
            @RequestBody Map<String, String> ruleInfo) {
        String scoreRule = ruleInfo.get("scoreRule");
        boolean result = evaluationItemService.updateScoreRule(itemId, scoreRule);
        if (result) {
            return ResponseEntity.ok("评分规则更新成功");
        }
        return ResponseEntity.badRequest().body("评分规则更新失败");
    }

    @Operation(summary = "批量保存测评项目", description = "批量创建或更新测评项目")
    @PostMapping("/batch-save")
    public ResponseEntity<?> batchSaveItems(
            @Parameter(name = "items", description = "测评项目列表", required = true) 
            @RequestBody List<EvaluationItem> items) {
        List<EvaluationItem> savedItems = evaluationItemService.batchSave(items);
        return ResponseEntity.ok(savedItems);
    }

    @Operation(summary = "根据项目类型获取测评项目", description = "查询指定类型的测评项目")
    @GetMapping("/type/{itemType}")
    public ResponseEntity<?> getItemsByType(
            @Parameter(name = "itemType", description = "项目类型", required = true) 
            @PathVariable String itemType) {
        List<EvaluationItem> items = evaluationItemService.findByItemType(itemType);
        return ResponseEntity.ok(items);
    }

    @Operation(summary = "添加测评项目", description = "创建新的测评项目")
    @PostMapping
    public ResponseEntity<?> addItem(
            @Parameter(name = "item", description = "测评项目信息", required = true) 
            @RequestBody EvaluationItem item) {
        boolean saved = evaluationItemService.save(item);
        if (saved) {
            return ResponseEntity.ok(item);
        }
        return ResponseEntity.badRequest().body("添加测评项目失败");
    }

    @Operation(summary = "更新测评项目", description = "更新指定ID的测评项目信息")
    @PutMapping("/{itemId}")
    public ResponseEntity<?> updateItem(
            @Parameter(name = "itemId", description = "测评项目ID", required = true) 
            @PathVariable Long itemId,
            @Parameter(name = "item", description = "更新后的测评项目信息", required = true) 
            @RequestBody EvaluationItem item) {
        item.setId(itemId);
        boolean updated = evaluationItemService.updateById(item);
        if (updated) {
            return ResponseEntity.ok(item);
        }
        return ResponseEntity.badRequest().body("更新测评项目失败");
    }

}