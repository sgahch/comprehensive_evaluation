import { defineStore } from 'pinia'

// 导出主题store
export { useThemeStore } from './theme.js'

// 用户相关状态管理
export const useUserStore = defineStore('user', {
  state: () => ({
    // 优先从 localStorage 初始化状态，防止刷新页面后状态丢失
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo')) || null,
  }),
  getters: {
    // [IMPROVEMENT] a more direct way to check login status
    isLoggedIn: (state) => !!state.token,
    getUserInfo: (state) => state.userInfo,
    getToken: (state) => state.token,

    // [MODIFIED] getRole getter is renamed to getRoleId for clarity
    getRoleId: (state) => {
      const info = state.userInfo; // 直接从 state 读取
      return info?.roleId || null;
    },
    isStudent: (state) => {
      const info = state.userInfo;
      return info?.roleId === 2; // 假设学生roleId=2
    },
    isAdmin: (state) => {
      const info = state.userInfo;
      return info?.roleId === 1; // 假设管理员roleId=1
    },
    isLeader: (state) => {
      const info = state.userInfo;
      return info?.roleId === 3; // 假设领导roleId=3
    }
  },
  actions: {
    // [MODIFIED] login action now correctly combines userInfo and roleId
    login(loginResponse) {
      const { user, token, roleId } = loginResponse;

      // 1. 将 roleId 合并到 user 对象中
      const fullUserInfo = { ...user, roleId };

      // 2. 更新状态
      this.userInfo = fullUserInfo;
      this.token = token;

      // 3. 持久化到 localStorage
      localStorage.setItem('userInfo', JSON.stringify(fullUserInfo));
      localStorage.setItem('token', token);
    },
    logout() {
      // 重置状态
      this.userInfo = null;
      this.token = '';

      // 清除本地存储
      localStorage.removeItem('userInfo');
      localStorage.removeItem('token');

      // 推荐：强制刷新或跳转到登录页以确保状态完全清除
      window.location.href = '/login';
    },
    updateUserInfo(newUserInfo) {
      // 更新时也确保 roleId 不丢失
      this.userInfo = { ...this.userInfo, ...newUserInfo };
      localStorage.setItem('userInfo', JSON.stringify(this.userInfo));
    },
    refreshToken(newToken) {
      this.token = newToken;
      localStorage.setItem('token', newToken);
    }
  }
})

// 系统配置状态管理 (无需修改)
export const useSystemStore = defineStore('system', {
  state: () => ({
    loading: false,
    theme: 'light',
    menuCollapsed: false,
    notifications: []
  }),
  actions: {
    setLoading(loading) {
      this.loading = loading
    },
    toggleTheme() {
      this.theme = this.theme === 'light' ? 'dark' : 'light'
      document.documentElement.classList.toggle('dark')
    },
    toggleMenu() {
      this.menuCollapsed = !this.menuCollapsed
    },
    addNotification(notification) {
      this.notifications.push({
        ...notification,
        id: Date.now() + Math.random(),
        timestamp: new Date().toISOString()
      })
    },
    removeNotification(id) {
      this.notifications = this.notifications.filter(notification => notification.id !== id)
    }
  }
})