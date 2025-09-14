import { http } from "../utils/axios";

// 用户相关API（按需求文档四角色系统优化）
export const userAPI = {
  // 用户登录（支持四种角色：USER_STU/USER_MON/USER_TCH/USER_ADM）
  login(data) {
    return http.post("/user/login", data);
  },

  // 用户注册
  register(data) {
    return http.post("/user/register", data);
  },

  // 获取用户信息
  getUserInfo() {
    return http.get("/user/info");
  },

  // 修改用户信息
  updateUserInfo(data) {
    return http.put("/user/info", data);
  },

  // 更新用户头像
  updateAvatar(data) {
    return http.put("/user/avatar", data);
  },

  // 上传用户头像文件
  uploadAvatar(file) {
    return http.upload("/file/upload/avatar", file);
  },

  // 修改密码
  changePassword(data) {
    return http.put("/user/password", data);
  },

  // 忘记密码
  forgotPassword(data) {
    return http.post("/user/forgot-password", data);
  },

  // 登出
  logout() {
    return http.post("/user/logout");
  },

  // 获取通知列表
  getNotifications(params) {
    return http.get("/user/notifications", params);
  },

  // 标记通知为已读
  markNotificationAsRead(id) {
    return http.put(`/user/notifications/${id}/read`);
  },

  // 根据角色获取用户列表
  getUsersByRole(role) {
    return http.get("/user/list", { params: { role } });
  },

  // 根据学院获取用户列表
  getUsersByCollege(collegeId) {
    return http.get("/user/list", { params: { collegeId } });
  },

  // 批量标记通知为已读
  markAllNotificationsAsRead() {
    return http.put("/user/notifications/read-all");
  },
};

export default userAPI;
