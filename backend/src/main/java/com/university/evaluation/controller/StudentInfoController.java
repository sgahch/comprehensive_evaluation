package com.university.evaluation.controller;

import com.university.evaluation.entity.StudentInfo;
import com.university.evaluation.service.StudentInfoService;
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
@RequestMapping("/student-info")
@Tag(name = "学生信息管理", description = "提供学生基本信息相关的API接口")
public class StudentInfoController {

    @Autowired
    private StudentInfoService studentInfoService;

    @Operation(summary = "根据学生ID获取学生信息", description = "查询指定学生ID的学生基本信息")
    @GetMapping("/student-id/{studentId}")
    public ResponseEntity<?> getStudentInfoByStudentId(
            @Parameter(name = "studentId", description = "学生ID，通常为学号", required = true) 
            @PathVariable String studentId) {
        StudentInfo studentInfo = studentInfoService.findByStudentId(studentId);
        if (studentInfo != null) {
            return ResponseEntity.ok(studentInfo);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "根据用户ID获取学生信息", description = "查询指定用户ID对应的学生基本信息")
    @GetMapping("/user-id/{userId}")
    public ResponseEntity<?> getStudentInfoByUserId(
            @Parameter(name = "userId", description = "用户ID", required = true) 
            @PathVariable Long userId) {
        StudentInfo studentInfo = studentInfoService.findByUserId(userId);
        if (studentInfo != null) {
            return ResponseEntity.ok(studentInfo);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "批量导入学生信息", description = "通过Excel文件批量导入学生基本信息")
    @PostMapping("/batch-import")
    public ResponseEntity<?> batchImport(
            @Parameter(name = "file", description = "包含学生信息的Excel文件", required = true) 
            @RequestParam("file") MultipartFile file) {
        try {
            List<StudentInfo> importedStudents = studentInfoService.batchImport(file);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "导入成功",
                    "count", importedStudents.size()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @Operation(summary = "根据班级ID获取学生列表", description = "查询指定班级下的所有学生信息")
    @GetMapping("/class-id/{classId}")
    public ResponseEntity<?> getStudentsByClassId(
            @Parameter(name = "classId", description = "班级ID", required = true) 
            @PathVariable Long classId) {
        List<StudentInfo> students = studentInfoService.findByClassId(classId);
        return ResponseEntity.ok(students);
    }

    @Operation(summary = "根据专业ID获取学生列表", description = "查询指定专业下的所有学生信息")
    @GetMapping("/major-id/{majorId}")
    public ResponseEntity<?> getStudentsByMajorId(
            @Parameter(name = "majorId", description = "专业ID", required = true) 
            @PathVariable Long majorId) {
        List<StudentInfo> students = studentInfoService.findByMajorId(majorId);
        return ResponseEntity.ok(students);
    }

    @Operation(summary = "根据院系ID获取学生列表", description = "查询指定院系下的所有学生信息")
    @GetMapping("/department-id/{departmentId}")
    public ResponseEntity<?> getStudentsByDepartmentId(
            @Parameter(name = "departmentId", description = "院系ID", required = true) 
            @PathVariable Long departmentId) {
        List<StudentInfo> students = studentInfoService.findByDepartmentId(departmentId);
        return ResponseEntity.ok(students);
    }

    @Operation(summary = "根据年级获取学生列表", description = "查询指定年级的所有学生信息")
    @GetMapping("/grade/{grade}")
    public ResponseEntity<?> getStudentsByGrade(
            @Parameter(name = "grade", description = "年级，格式如2023", required = true) 
            @PathVariable String grade) {
        List<StudentInfo> students = studentInfoService.findByGrade(grade);
        return ResponseEntity.ok(students);
    }

    @Operation(summary = "更新学生信息", description = "更新学生的基本信息")
    @PutMapping
    public ResponseEntity<?> updateStudentInfo(
            @Parameter(name = "studentInfo", description = "学生信息对象", required = true) 
            @RequestBody StudentInfo studentInfo) {
        boolean updated = studentInfoService.updateById(studentInfo);
        if (updated) {
            return ResponseEntity.ok(studentInfo);
        }
        return ResponseEntity.badRequest().body("更新失败");
    }

    @Operation(summary = "添加学生信息", description = "创建新的学生基本信息")
    @PostMapping
    public ResponseEntity<?> addStudentInfo(
            @Parameter(name = "studentInfo", description = "学生信息对象", required = true) 
            @RequestBody StudentInfo studentInfo) {
        boolean saved = studentInfoService.save(studentInfo);
        if (saved) {
            return ResponseEntity.ok(studentInfo);
        }
        return ResponseEntity.badRequest().body("添加失败");
    }

}