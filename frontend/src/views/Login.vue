<template>
  <div class="login-bg">
    <div class="login-panel">
      <div class="login-title">大学生综合测评系统</div>
      <div class="login-subtitle">欢迎登录，请输入您的账号信息</div>
      <el-form ref="loginFormRef" :model="loginForm" :rules="loginRules" class="login-form" label-position="top" @keyup.enter="handleLogin">
        <el-form-item prop="username" label="用户名">
          <el-input v-model="loginForm.username" placeholder="请输入用户名" clearable autofocus />
        </el-form-item>
        <el-form-item prop="password" label="密码">
          <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" clearable show-password />
        </el-form-item>
        <el-form-item prop="role" label="角色">
          <el-select v-model="loginForm.role" placeholder="请选择您的角色" style="width: 100%;">
            <el-option label="学生" value="student" />
            <el-option label="管理员" value="admin" />
            <el-option label="领导" value="leader" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-checkbox v-model="loginForm.remember">记住我</el-checkbox>
          <el-link type="primary" @click.prevent="handleForgotPassword" style="float:right;">忘记密码？</el-link>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin" :disabled="loading" size="large" style="width:100%">{{ loading ? '登录中...' : '登录' }}</el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">© 2024 大学生综合测评系统 版权所有</div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
// [MODIFIED] 使用绝对不会出错的相对路径
import { useUserStore } from '../store/index.js'
import { ElMessage } from 'element-plus'
import { userAPI } from '../api/user.js'

const router = useRouter()
const userStore = useUserStore()
const loginFormRef = ref(null)

const loginForm = reactive({
  username: '',
  password: '',
  role: '',
  remember: false
})

const loginRules = {
  username: [ { required: true, message: '请输入用户名', trigger: 'blur' } ],
  password: [ { required: true, message: '请输入密码', trigger: 'blur' } ],
  role: [ { required: true, message: '请选择您的角色', trigger: 'change' } ]
}

const loading = ref(false)

const handleLogin = () => {
  if (!loginFormRef.value) return;

  loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true;
      try {
        const loginData = {
          username: loginForm.username.trim(),
          password: loginForm.password
        };

        const loginResult = await userAPI.login(loginData);
        ElMessage.success('登录成功！');
        userStore.login(loginResult);

        if (loginForm.remember) {
          localStorage.setItem('loginForm', JSON.stringify({
            username: loginForm.username,
            role: loginForm.role,
            remember: true
          }));
        } else {
          localStorage.removeItem('loginForm');
        }

        const userRealRoleId = userStore.getRoleId;
        const roleMap = { 'admin': 1, 'student': 2, 'leader': 3 };

        if (roleMap[loginForm.role] !== userRealRoleId) {
          ElMessage.error('您选择的角色与账号实际角色不符！');
          userStore.logout();
          return;
        }

        switch (userRealRoleId) {
          case 1: router.push('/admin/dashboard'); break;
          case 2: router.push('/student/dashboard'); break;
          case 3: router.push('/leader/dashboard'); break;
          default:
            ElMessage.warning('角色未知，无法跳转');
            router.push('/');
        }
      } catch (error) {
        console.error('登录流程失败:', error);
      } finally {
        loading.value = false;
      }
    } else {
      ElMessage.error('请检查输入项是否完整');
      return false;
    }
  });
}

const handleForgotPassword = () => {
  ElMessage.info('忘记密码功能即将上线，请联系管理员重置密码')
}

const initLoginForm = () => {
  try {
    const savedForm = localStorage.getItem('loginForm')
    if (savedForm) {
      const parsedForm = JSON.parse(savedForm)
      if (parsedForm.remember) {
        loginForm.username = parsedForm.username || '';
        loginForm.role = parsedForm.role || '';
        loginForm.remember = true;
      }
    }
  } catch (error) {
    console.error('读取记住的登录信息失败:', error)
  }
}

onMounted(() => {
  initLoginForm();
});
</script>

<style scoped>
/* 您的样式代码无需修改 */
.login-bg { min-height: 100vh; width: 100vw; background: linear-gradient(120deg, #667eea 0%, #764ba2 100%); display: flex; align-items: center; justify-content: center; }
.login-panel { background: #fff; border-radius: 18px; box-shadow: 0 8px 32px rgba(0,0,0,0.12); padding: 48px; width: 100%; max-width: 420px; display: flex; flex-direction: column; align-items: center; }
.login-title { font-size: 2.2rem; font-weight: 700; color: #222; margin-bottom: 8px; text-align: center; }
.login-subtitle { color: #888; font-size: 1rem; margin-bottom: 32px; text-align: center; }
.login-form { width: 100%; }
.login-footer { margin-top: 32px; color: #999; font-size: 14px; text-align: center; }
</style>