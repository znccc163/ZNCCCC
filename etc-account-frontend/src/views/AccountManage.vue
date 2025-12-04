<template>
  <div class="account-manage-container">
    <el-container>
      <el-aside width="200px">
        <Sidebar />
      </el-aside>
      
      <el-container>
        <el-header>
          <Header />
        </el-header>
        
        <el-main>
          <el-card>
            <template #header>
              <div class="card-header">
                <span>账户管理</span>
                <el-button type="primary" @click="handleRecharge">充值</el-button>
              </div>
            </template>
            
            <el-descriptions :column="2" border>
              <el-descriptions-item label="账户号">
                {{ accountInfo.accountNo || '-' }}
              </el-descriptions-item>
              <el-descriptions-item label="余额">
                <span style="color: #409EFF; font-size: 24px; font-weight: bold;">
                  ¥{{ accountInfo.balance || '0.00' }}
                </span>
              </el-descriptions-item>
              <el-descriptions-item label="状态">
                <el-tag :type="accountInfo.status === 1 ? 'success' : 'danger'">
                  {{ accountInfo.status === 1 ? '正常' : '冻结' }}
                </el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="创建时间">
                {{ accountInfo.createTime || '-' }}
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
          
          <el-card style="margin-top: 20px;">
            <template #header>
              <span>充值记录</span>
            </template>
            
            <el-table :data="rechargeRecords" style="width: 100%">
              <el-table-column prop="amount" label="金额">
                <template #default="{ row }">
                  ¥{{ row.amount }}
                </template>
              </el-table-column>
              <el-table-column prop="paymentMethod" label="支付方式">
                <template #default="{ row }">
                  {{ getPaymentMethodText(row.paymentMethod) }}
                </template>
              </el-table-column>
              <el-table-column prop="paymentNo" label="交易号" />
              <el-table-column prop="status" label="状态">
                <template #default="{ row }">
                  <el-tag :type="row.status === 1 ? 'success' : 'warning'">
                    {{ row.status === 1 ? '成功' : '待支付' }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="时间" />
            </el-table>
          </el-card>
        </el-main>
      </el-container>
    </el-container>
    
    <!-- 充值对话框 -->
    <el-dialog v-model="dialogVisible" title="账户充值" width="400px">
      <el-form
        ref="rechargeFormRef"
        :model="rechargeForm"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="充值金额" prop="amount">
          <el-input-number
            v-model="rechargeForm.amount"
            :min="1"
            :max="10000"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>
        
        <el-form-item label="支付方式" prop="paymentMethod">
          <el-radio-group v-model="rechargeForm.paymentMethod">
            <el-radio label="WECHAT">微信支付</el-radio>
            <el-radio label="ALIPAY">支付宝</el-radio>
            <el-radio label="BANKCARD">银行卡</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitRecharge" :loading="loading">
          确定充值
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'  // ← 添加这个导入
import { ElMessage } from 'element-plus'
import Header from '@/components/Header.vue'
import Sidebar from '@/components/Sidebar.vue'
import { getAccountByUserId, recharge } from '@/api/account'
import { useUserStore } from '@/store/user'

const router = useRouter()  // ← 添加这行
const userStore = useUserStore()

const accountInfo = ref({
  accountNo: '',
  balance: 0,
  status: 1,
  createTime: ''
})
const rechargeRecords = ref([])
const dialogVisible = ref(false)
const rechargeFormRef = ref(null)
const loading = ref(false)

const rechargeForm = reactive({
  accountId: null,
  amount: 100,
  paymentMethod: 'WECHAT'
})

const rules = {
  amount: [
    { required: true, message: '请输入充值金额', trigger: 'blur' },
    { type: 'number', min: 1, max: 10000, message: '金额必须在1-10000之间', trigger: 'blur' }
  ],
  paymentMethod: [
    { required: true, message: '请选择支付方式', trigger: 'change' }
  ]
}

// 加载账户信息
const loadAccountInfo = async () => {
  console.log('====== 开始加载账户信息 ======')
  console.log('userStore.isLoggedIn:', userStore.isLoggedIn)
  console.log('userStore.userId:', userStore.userId)
  console.log('userStore.user:', JSON.stringify(userStore.user))
  
  if (!userStore.isLoggedIn) {
    console.warn('用户未登录')
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  if (!userStore.userId) {
    console.error('用户ID为空')
    ElMessage.error('用户信息异常，请重新登录')
    userStore.logout()
    router.push('/login')
    return
  }
  
  try {
    console.log('调用 API，userId:', userStore.userId)
    
    const response = await getAccountByUserId(userStore.userId)
    
    console.log('API 响应:', response)
    
    if (response && response.data) {
      accountInfo.value = {
        id: response.data.id,
        accountNo: response.data.accountNo,
        balance: Number(response.data.balance).toFixed(2),
        status: response.data.status,
        createTime: response.data.createTime
      }
      
      rechargeForm.accountId = response.data.id
      
      if (response.data.rechargeRecords) {
        rechargeRecords.value = response.data.rechargeRecords
      }
      
      console.log('✅ 账户信息加载成功:', accountInfo.value)
      ElMessage.success('账户信息加载成功')
    } else {
      console.error('响应数据为空')
      ElMessage.error('账户信息加载失败：响应数据为空')
    }
  } catch (error) {
    console.error('====== 加载账户信息失败 ======')
    console.error('错误类型:', error.name)
    console.error('错误信息:', error.message)
    console.error('错误对象:', error)
    console.error('响应数据:', error.response?.data)
    console.error('响应状态:', error.response?.status)
    console.error('请求配置:', error.config)
    
    // 处理不同的错误情况
    if (error.response) {
      // 服务器返回了错误响应
      const status = error.response.status
      const message = error.response.data?.message || '未知错误'
      
      if (status === 404) {
        ElMessage.error('账户不存在，请联系管理员')
      } else if (status === 401) {
        ElMessage.error('登录已过期，请重新登录')
        userStore.logout()
        router.push('/login')
      } else {
        ElMessage.error(`加载失败：${message}`)
      }
    } else if (error.request) {
      // 请求已发出，但没有收到响应
      console.error('没有收到服务器响应')
      ElMessage.error('网络错误：无法连接到服务器')
    } else {
      // 请求配置出错
      ElMessage.error('请求配置错误：' + error.message)
    }
  }
}


// 打开充值对话框
const handleRecharge = () => {
  if (!accountInfo.value.id) {
    ElMessage.warning('账户信息未加载，请刷新页面')
    return
  }
  
  // 重置表单
  rechargeForm.accountId = accountInfo.value.id
  rechargeForm.amount = 100
  rechargeForm.paymentMethod = 'WECHAT'
  
  dialogVisible.value = true
}

// 提交充值
const handleSubmitRecharge = async () => {
  try {
    // 验证表单
    await rechargeFormRef.value.validate()
    
    loading.value = true
    
    // 调用充值 API
    const response = await recharge(rechargeForm)
    
    if (response && response.success) {
      ElMessage.success('充值成功')
      dialogVisible.value = false
      
      // 刷新账户信息
      await loadAccountInfo()
    } else {
      ElMessage.error(response?.message || '充值失败')
    }
  } catch (error) {
    console.error('充值失败:', error)
    
    if (error !== 'cancel') {  // 不是表单验证取消
      ElMessage.error('充值失败：' + (error.message || '未知错误'))
    }
  } finally {
    loading.value = false
  }
}

// 获取支付方式文本
const getPaymentMethodText = (method) => {
  const map = {
    WECHAT: '微信支付',
    ALIPAY: '支付宝',
    BANKCARD: '银行卡'
  }
  return map[method] || method
}

// 组件挂载时加载数据
onMounted(() => {
  console.log('AccountManage 组件已挂载')
  loadAccountInfo()
})
</script>

<style scoped>
.account-manage-container {
  height: 100vh;
}

.el-header {
  background-color: #ffffff;
  box-shadow: 0 2px 4px rgba(0,0,0,.08);
  display: flex;
  align-items: center;
}

.el-aside {
  background-color: #304156;
}

.el-main {
  background-color: #f0f2f5;
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

:deep(.el-descriptions__label) {
  font-weight: bold;
}

:deep(.el-table) {
  margin-top: 20px;
}
</style>
