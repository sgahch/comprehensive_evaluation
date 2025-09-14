package com.university.evaluation.controller;
import com.university.evaluation.common.ResponseResult;
import com.university.evaluation.domain.dto.StudentInfoDTO;
import com.university.evaluation.entity.StudentInfo;
import com.university.evaluation.service.StudentInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@Slf4j
@RestController
@RequestMapping("/student-info")
@Tag(name = "学生信息管理", description = "提供学生基本信息的管理相关API接口")
public class StudentInfoController {

    @Autowired
    private StudentInfoService studentInfoService;

    /**
     * 获取当前登录学生的详细信息
     */
    @Operation(summary = "获取当前学生信息", description = "根据当前登录用户的身份获取其详细学生信息")
    @GetMapping("/me")
    public ResponseResult<StudentInfo> getMyStudentInfo() {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求获取当前学生信息, 学号: {}", studentId);
        return studentInfoService.findByStudentId(studentId);
    }

    /**
     * 更新当前登录学生的信息
     */
    @Operation(summary = "更新当前学生信息", description = "更新当前登录学生的个人信息")
    @PutMapping("/update")
    public ResponseResult<StudentInfo> updateMyStudentInfo(@RequestBody StudentInfoDTO studentInfoDTO) {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求更新学生信息, 学号: {}", studentId);
        return studentInfoService.updateStudentInfo(studentId, studentInfoDTO);
    }

    /**
     * 绑定学生信息
     */
    @Operation(summary = "绑定学生信息", description = "为当前登录用户绑定详细学生信息")
    @PostMapping("/bind")
    public ResponseResult<StudentInfo> bindStudentInfo(@RequestBody StudentInfoDTO studentInfoDTO) {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求绑定学生信息, 学号: {}", studentId);
        return studentInfoService.bindStudentInfo(studentId, studentInfoDTO);
    }

    /**
     * 获取当前学生成绩概览
     */
    @Operation(summary = "获取学生成绩概览", description = "获取当前登录学生的总体成绩概览")
    @GetMapping("/score-overview")
    public ResponseResult<?> getMyScoreOverview() {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求获取成绩概览, 学号: {}", studentId);
        return studentInfoService.getScoreOverview(studentId);
    }

    /**
     * 获取当前学生评价统计
     */
    @Operation(summary = "获取学生评价统计", description = "获取当前登录学生的评价统计信息")
    @GetMapping("/evaluation-stats")
    public ResponseResult<?> getMyEvaluationStats() {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求获取评价统计, 学号: {}", studentId);
        return studentInfoService.getEvaluationStats(studentId);
    }

    /**
     * 获取当前学生预警信息
     */
    @Operation(summary = "获取学生预警信息", description = "获取当前登录学生的预警信息")
    @GetMapping("/warnings")
    public ResponseResult<?> getMyStudentWarnings() {
        String studentId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("请求获取预警信息, 学号: {}", studentId);
        return studentInfoService.getStudentWarnings(studentId);
    }

    /**
     * [管理员] 根据学号获取指定学生信息
     */
    @Operation(summary = "[管理员]获取指定学生信息", description = "根据学号获取任意学生的详细信息")
// @PreAuthorize("hasRole('ADMIN')") // 推荐使用方法级安全
    @GetMapping("/by-id/{studentId}")
    public ResponseResult<StudentInfo> getStudentInfoById(@PathVariable String studentId) {
        log.info("请求获取指定学生信息, 学号: {}", studentId);
        return studentInfoService.getStudentInfoById(studentId);
    }

    /**
     * [管理员] 获取学生列表（分页/筛选）
     */
    @Operation(summary = "[管理员]获取学生列表", description = "分页、筛选查询学生列表")
// @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/list")
    public ResponseResult<Map<String, Object>> getStudentList(@RequestParam Map<String, Object> params) {
        log.info("请求获取学生列表, 参数: {}", params);
        return studentInfoService.getStudentList(params);
    }
}