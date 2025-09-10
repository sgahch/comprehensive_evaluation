<template>
  <div class="personal-info">
    <el-card class="info-card">
      <template #header>
        <div class="card-header">
          <span>个人信息</span>
          <el-button 
            type="primary" 
            size="small" 
            @click="toggleEdit"
            v-if="!isEditing"
          >
            编辑信息
          </el-button>
        </div>
      </template>
      
      <div class="info-content">
        <!-- 基本信息 -->
        <div class="basic-info">
          <div class="avatar-section">
            <el-avatar :src="userInfo.avatar" class="user-avatar">{{ userInfo.name?.[0] }}</el-avatar>
            <div class="avatar-actions" v-if="isEditing">
              <el-button type="text" size="small" @click="handleAvatarUpload">更换头像</el-button>
              <input ref="avatarInput" type="file" accept="image/*" style="display: none" @change="onAvatarChange">
            </div>
          </div>
          
          <div class="info-details">
            <el-form ref="infoForm" :model="userInfo" :rules="infoRules" label-width="100px">
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="姓名" prop="name">
                    <el-input v-model="userInfo.name" :disabled="!isEditing" placeholder="请输入姓名"></el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="学号" prop="studentId">
                    <el-input v-model="userInfo.studentId" disabled placeholder="请输入学号"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
              
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="性别" prop="gender">
                    <el-select v-model="userInfo.gender" :disabled="!isEditing" placeholder="请选择性别">
                      <el-option label="男" value="male"></el-option>
                      <el-option label="女" value="female"></el-option>
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="出生日期" prop="birthDate">
                    <el-date-picker
                      v-model="userInfo.birthDate"
                      type="date"
                      :disabled="!isEditing"
                      placeholder="选择日期"
                      style="width: 100%;"
                    ></el-date-picker>
                  </el-form-item>
                </el-col>
              </el-row>
              
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="学院" prop="college">
                    <el-input v-model="userInfo.college" :disabled="!isEditing" placeholder="请输入学院"></el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="专业" prop="major">
                    <el-input v-model="userInfo.major" :disabled="!isEditing" placeholder="请输入专业"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
              
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="班级" prop="className">
                    <el-input v-model="userInfo.className" :disabled="!isEditing" placeholder="请输入班级"></el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="年级" prop="grade">
                    <el-input v-model="userInfo.grade" :disabled="!isEditing" placeholder="请输入年级"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
              
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item label="联系电话" prop="phone">
                    <el-input v-model="userInfo.phone" :disabled="!isEditing" placeholder="请输入联系电话"></el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="电子邮箱" prop="email">
                    <el-input v-model="userInfo.email" :disabled="!isEditing" placeholder="请输入电子邮箱"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
              
              <el-row :gutter="20">
                <el-col :span="24">
                  <el-form-item label="家庭地址" prop="address">
                    <el-input v-model="userInfo.address" :disabled="!isEditing" placeholder="请输入家庭地址"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
            </el-form>
          </div>
        </div>
        
        <!-- 编辑操作按钮 -->
        <div class="edit-actions" v-if="isEditing">
          <el-button type="primary" @click="handleSave">保存</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </div>
      </div>
    </el-card>
    
    <!-- 账户安全 -->
    <el-card class="security-card">
      <template #header>
        <div class="card-header">
          <span>账户安全</span>
        </div>
      </template>
      
      <div class="security-content">
        <el-table :data="securityItems" style="width: 100%" border :show-header="false">
          <el-table-column prop="title" width="200px">
            <template #default="{ row }">
              <div class="security-title">{{ row.title }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="status">
            <template #default="{ row }">
              <div class="security-status">
                <el-tag v-if="row.title === '登录密码'" type="success">已设置</el-tag>
                <el-tag v-else-if="row.title === '手机验证'" :type="userInfo.phoneVerified ? 'success' : 'warning'">
                  {{ userInfo.phoneVerified ? '已验证' : '未验证' }}
                </el-tag>
                <el-tag v-else-if="row.title === '邮箱验证'" :type="userInfo.emailVerified ? 'success' : 'warning'">
                  {{ userInfo.emailVerified ? '已验证' : '未验证' }}
                </el-tag>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="action" width="120px" fixed="right">
            <template #default="{ row }">
              <el-button type="text" @click="handleSecurityAction(row)">{{ row.action }}</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useUserStore } from '../../store'
import { ElMessage, ElMessageBox } from 'element-plus'
import { userAPI } from '../../api'

const userStore = useUserStore()

// 用户信息数据
const userInfo = reactive({
  name: '',
  studentId: '',
  gender: '',
  birthDate: '',
  college: '',
  major: '',
  className: '',
  grade: '',
  phone: '',
  email: '',
  address: '',
  avatar: '',
  phoneVerified: false,
  emailVerified: false
})

// 原始用户信息（用于取消编辑）
const originalUserInfo = {}

// 编辑状态
const isEditing = ref(false)

// 表单验证规则
const infoRules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  studentId: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  birthDate: [
    { required: true, message: '请选择出生日期', trigger: 'change' }
  ],
  college: [
    { required: true, message: '请输入学院', trigger: 'blur' }
  ],
  major: [
    { required: true, message: '请输入专业', trigger: 'blur' }
  ],
  className: [
    { required: true, message: '请输入班级', trigger: 'blur' }
  ],
  grade: [
    { required: true, message: '请输入年级', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入电子邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ],
  address: [
    { required: true, message: '请输入家庭地址', trigger: 'blur' }
  ]
}

// 表单引用
const infoForm = ref(null)
const avatarInput = ref(null)

// 账户安全项
const securityItems = ref([
  {
    title: '登录密码',
    action: '修改'
  },
  {
    title: '手机验证',
    action: '验证'
  },
  {
    title: '邮箱验证',
    action: '验证'
  }
])

// 切换编辑状态
const toggleEdit = () => {
  isEditing.value = true
  // 保存原始数据用于取消操作
  Object.assign(originalUserInfo, userInfo)
}

// 处理头像上传
const handleAvatarUpload = () => {
  if (avatarInput.value) {
    avatarInput.value.click()
  }
}

// 头像文件变化处理
const onAvatarChange = async (event) => {
  const file = event.target.files[0]
  if (!file) return
  
  // 检查文件类型和大小
  const isImage = file.type.startsWith('image/')
  const isLt5M = file.size / 1024 / 1024 < 5
  
  if (!isImage) {
    ElMessage.error('请上传图片文件')
    return
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB')
    return
  }
  
  try {
    // 这里应该调用上传头像的API
    // 为了演示，我们使用FileReader将图片转换为DataURL
    const reader = new FileReader()
    reader.onload = (e) => {
      userInfo.avatar = e.target.result
    }
    reader.readAsDataURL(file)
    
    // 清空input值，以便可以重复选择同一个文件
    event.target.value = ''
  } catch (error) {
    ElMessage.error('上传失败，请重试')
  }
}

// 保存修改
const handleSave = async () => {
  try {
    // 验证表单
    await infoForm.value.validate()
    
    // 调用API保存用户信息
    const res = await userAPI.updateUserInfo(userInfo)
    
    if (res.code === 200) {
      // 更新成功
      ElMessage.success('保存成功')
      isEditing.value = false
      
      // 更新store中的用户信息
      userStore.updateUserInfo(userInfo)
    } else {
      ElMessage.error(res.message || '保存失败，请重试')
    }
  } catch (error) {
    // 处理表单验证失败或其他错误
    if (error.name !== 'Error') {
      ElMessage.error('请检查输入信息是否正确')
    }
  }
}

// 取消编辑
const handleCancel = () => {
  isEditing.value = false
  // 恢复原始数据
  Object.assign(userInfo, originalUserInfo)
}

// 处理账户安全操作
const handleSecurityAction = (row) => {
  switch (row.title) {
    case '登录密码':
      handleChangePassword()
      break
    case '手机验证':
      handleVerifyPhone()
      break
    case '邮箱验证':
      handleVerifyEmail()
      break
  }
}

// 修改密码
const handleChangePassword = () => {
  ElMessageBox.prompt(
    '请输入新密码',
    '修改密码',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      inputType: 'password',
      inputPattern: /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}$/,
      inputErrorMessage: '密码长度至少8位，且包含字母和数字'
    }
  ).then(async ({ value }) => {
    // 调用修改密码API
    try {
      const res = await userAPI.changePassword({ newPassword: value })
      if (res.code === 200) {
        ElMessage.success('密码修改成功，请重新登录')
        setTimeout(() => {
          userStore.logout()
          window.location.href = '/login'
        }, 1500)
      } else {
        ElMessage.error(res.message || '密码修改失败，请重试')
      }
    } catch (error) {
      ElMessage.error('密码修改失败，请重试')
    }
  }).catch(() => {
    // 取消操作
  })
}

// 手机验证
const handleVerifyPhone = () => {
  if (userInfo.phoneVerified) {
    ElMessage.info('您的手机号已验证')
  } else {
    ElMessageBox.confirm(
      '确定要发送验证码到您的手机吗？',
      '手机验证',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      // 调用发送验证码API
      ElMessage.success('验证码已发送到您的手机')
      // 这里可以打开验证码输入弹窗
    }).catch(() => {
      // 取消操作
    })
  }
}

// 邮箱验证
const handleVerifyEmail = () => {
  if (userInfo.emailVerified) {
    ElMessage.info('您的邮箱已验证')
  } else {
    ElMessageBox.confirm(
      '确定要发送验证链接到您的邮箱吗？',
      '邮箱验证',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      // 调用发送验证邮件API
      ElMessage.success('验证链接已发送到您的邮箱')
    }).catch(() => {
      // 取消操作
    })
  }
}

// 加载用户信息
const loadUserInfo = async () => {
  try {
    // 从store获取用户信息
    const storeUserInfo = userStore.getUserInfo
    if (storeUserInfo) {
      Object.assign(userInfo, storeUserInfo)
    }
    
    // 调用API获取详细用户信息
    const res = await userAPI.getUserInfo()
    if (res.code === 200) {
      Object.assign(userInfo, res.data)
      // 更新store中的用户信息
      userStore.updateUserInfo(res.data)
    }
  } catch (error) {
    console.error('加载用户信息失败:', error)
  }
}

// 页面挂载时加载用户信息
onMounted(() => {
  loadUserInfo()
})
</script>

<style scoped>
.personal-info {
  width: 100%;
}

/* 卡片样式 */
.info-card,
.security-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

/* 基本信息部分 */
.info-content {
  padding: 20px 0;
}

.basic-info {
  display: flex;
  gap: 40px;
}

/* 头像部分 */
.avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
}

.user-avatar {
  width: 120px;
  height: 120px;
  font-size: 48px;
  cursor: pointer;
}

.avatar-actions {
  text-align: center;
}

/* 信息详情部分 */
.info-details {
  flex: 1;
}

/* 编辑操作按钮 */
.edit-actions {
  margin-top: 20px;
  text-align: right;
}

.edit-actions .el-button {
  margin-left: 12px;
}

/* 账户安全部分 */
.security-content {
  padding: 10px 0;
}

.security-title {
  font-size: 14px;
  color: #303133;
}

.security-status {
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .basic-info {
    flex-direction: column;
    gap: 20px;
  }
  
  .avatar-section {
    align-items: flex-start;
  }
  
  .el-row {
    display: block;
  }
  
  .el-col {
    width: 100%;
    margin-bottom: 10px;
  }
}
</style>