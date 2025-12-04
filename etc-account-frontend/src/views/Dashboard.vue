<template>
  <div class="dashboard-container">
    <el-container>
      <el-aside width="200px">
        <Sidebar />
      </el-aside>
      
      <el-container>
        <el-header>
          <Header />
        </el-header>
        
        <el-main>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-card>
                <el-statistic title="账户余额" :value="balance" suffix="元" />
              </el-card>
            </el-col>
            
            <el-col :span="6">
              <el-card>
                <el-statistic title="车辆数量" :value="vehicleCount" suffix="辆" />
              </el-card>
            </el-col>
            
            <el-col :span="6">
              <el-card>
                <el-statistic title="本月通行次数" :value="monthTollCount" suffix="次" />
              </el-card>
            </el-col>
            
            <el-col :span="6">
              <el-card>
                <el-statistic title="本月消费" :value="monthExpense" suffix="元" />
              </el-card>
            </el-col>
          </el-row>
          
          <el-row :gutter="20" style="margin-top: 20px;">
            <el-col :span="12">
              <el-card header="最近通行记录">
                <el-table :data="recentTollRecords" style="width: 100%">
                  <el-table-column prop="plateNumber" label="车牌号" />
                  <el-table-column prop="exitGate" label="出口" />
                  <el-table-column prop="actualAmount" label="费用" />
                  <el-table-column prop="exitTime" label="时间" />
                </el-table>
              </el-card>
            </el-col>
            
            <el-col :span="12">
              <el-card header="消费趋势">
                <TollChart :data="chartData" />
              </el-card>
            </el-col>
          </el-row>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Header from '@/components/Header.vue'
import Sidebar from '@/components/Sidebar.vue'
import TollChart from '@/components/TollChart.vue'
import { getAccountByUserId } from '@/api/account'
import { getAllVehicles } from '@/api/vehicle'
import { getTollRecords } from '@/api/toll'
import { getUser } from '@/utils/auth'

const balance = ref(0)
const vehicleCount = ref(0)
const monthTollCount = ref(0)
const monthExpense = ref(0)
const recentTollRecords = ref([])
const chartData = ref([])

const loadDashboardData = async () => {
  const user = getUser()
  if (!user) return
  
  try {
    // 加载账户余额
    const accountRes = await getAccountByUserId(user.id)
    balance.value = accountRes.data.balance
    
    // 加载车辆数量
    const vehiclesRes = await getAllVehicles()
    vehicleCount.value = vehiclesRes.data.length
    
    // 加载最近通行记录
    if (vehiclesRes.data.length > 0) {
      const tollRes = await getTollRecords(vehiclesRes.data[0].plateNumber)
      recentTollRecords.value = tollRes.data.slice(-5)
      
      // 计算本月统计
      const now = new Date()
      const monthStart = new Date(now.getFullYear(), now.getMonth(), 1)
      const monthRecords = tollRes.data.filter(r => 
        new Date(r.exitTime) >= monthStart
      )
      
      monthTollCount.value = monthRecords.length
      monthExpense.value = monthRecords.reduce((sum, r) => 
        sum + parseFloat(r.actualAmount), 0
      )
    }
  } catch (error) {
    console.error('加载数据失败', error)
  }
}

onMounted(() => {
  loadDashboardData()
})
</script>

<style scoped>
.dashboard-container {
  height: 100vh;
}

.el-header {
  background-color: #ffffff;
  box-shadow: 0 2px 4px rgba(0,0,0,.08);
}

.el-aside {
  background-color: #304156;
}

.el-main {
  background-color: #f0f2f5;
  padding: 20px;
}
</style>
