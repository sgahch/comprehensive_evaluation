import { http } from '../utils/axios'

// 用户相关API
export const userAPI = {
  // 用户登录
  login(data) {
    return http.post('/user/login', data)
  },
  
  // 用户注册
  register(data) {
    return http.post('/user/register', data)
  },
  
  // 获取用户信息
  getUserInfo() {
    return http.get('/user/info')
  },
  
  // 修改用户信息
  updateUserInfo(data) {
    return http.put('/user/info', data)
  },
  
  // 修改密码
  changePassword(data) {
    return http.put('/user/password', data)
  },
  
  // 忘记密码
  forgotPassword(data) {
    return http.post('/user/forgot-password', data)
  },
  
  // 登出
  logout() {
    return http.post('/user/logout')
  },
  
  // 获取通知列表
  getNotifications(params) {
    return http.get('/user/notifications', params)
  },
  
  // 标记通知为已读
  markNotificationAsRead(id) {
    return http.put(`/user/notifications/${id}/read`)
  },
  
  // 批量标记通知为已读
  markAllNotificationsAsRead() {
    return http.put('/user/notifications/read-all')
  }
}

export default userAPI