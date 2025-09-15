import { http } from "../utils/axios";

// 学生相关API
export const studentAPI = {
  // 获取当前学生信息
  getMyInfo() {
    return http.get("/student-info/me");
  },

  // 更新当前学生信息
  updateMyInfo(data) {
    return http.put("/student-info/update", data);
  },

  // 绑定学生信息
  bindStudentInfo(data) {
    return http.post("/student-info/bind", data);
  },

  // 获取Dashboard统计数据
  getDashboardStats() {
    return http.get("/student-info/dashboard-stats");
  },

  // 获取成绩概览
  getScoreOverview() {
    return http.get("/student-info/score-overview");
  },

  // 获取评价统计
  getEvaluationStats() {
    return http.get("/student-info/evaluation-stats");
  },

  // 获取预警信息
  getWarnings() {
    return http.get("/student-info/warnings");
  },

  // 获取学生成绩详情列表
  getScoreDetails(params) {
    return http.get("/student-score-detail/my-list", params);
  },

  // 获取学生总成绩
  getTotalScore() {
    return http.get("/student-total-score/my-score");
  },

  // 提交测评项目得分
  submitScore(data) {
    return http.post("/student-score-detail/submit", data);
  },

  // 更新测评项目得分
  updateScore(id, data) {
    return http.put(`/student-score-detail/update/${id}`, data);
  },

  // 获取待办事项
  getTodos() {
    return http.get("/student-info/todos");
  },

  // 获取成绩趋势数据
  getScoreTrend(semester) {
    return http.get("/student-info/score-trend", { params: { semester } });
  }
};

export default studentAPI;