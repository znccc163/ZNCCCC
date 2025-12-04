<template>
  <div class="toll-record-container">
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
                <span>通行记录</span>
              </div>
            </template>
            
            <el-form :inline="true" :model="queryForm" class="search-form">
              <el-form-item label="车牌号">
                <el-select v-model="queryForm.plateNumber" placeholder="请选择车牌" clearable>
                  <el-option
                    v-for="vehicle in vehicleList"
                    :key="vehicle.id"
                    :label="vehicle.plateNumber"
                    :value="vehicle.plateNumber"
                  />
                </el-select>
              </el-form-item>
              
              <el-form-item label="日期范围">
                <el-date-picker
                  v-model="queryForm.dateRange"
                  type="daterange"
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  value-format="YYYY-MM-DD"
                />
              </el-form-item>
              
              <el-form-item>
                <el-button type="primary" @click="handleQuery">查询</el-button>
                <el-button @click="handleReset">重置</el-button>
              </el-form-item>
            </el-form>
            
            <el-table :data="tollRecords" border stripe style="width: 100%">
              <el-table-column prop="plateNumber" label="车牌号" width="120" />
              <el-table-column prop="entryGate" label="入口" width="150" />
              <el-table-column prop="exitGate" label="出口" width="150" />
              <el-table-column prop="distance" label="距离(km)" width="100" align="right">
                <template #default="{ row }">
                  {{ row.distance || '0' }}
                </template>
              </el-table-column>
              <el-table-column prop="amount" label="应收费用" width="100" align="right">
                <template #default="{ row }">
                  ¥{{ parseFloat(row.amount || 0).toFixed(2) }}
                </template>
              </el-table-column>
              <el-table-column prop="discountAmount" label="优惠金额" width="100" align="right">
                <template #default="{ row }">
                  ¥{{ parseFloat(row.discountAmount || 0).toFixed(2) }}
                </template>
              </el-table-column>
              <el-table-column prop="actualAmount" label="实际费用" width="100" align="right">
                <template #default="{ row }">
                  <span style="color: #409EFF; font-weight: bold;">
                    ¥{{ parseFloat(row.actualAmount || 0).toFixed(2) }}
                  </span>
                </template>
              </el-table-column>
              <el-table-column prop="exitTime" label="通行时间" width="180" />
              <el-table-column prop="transactionId" label="交易号" min-width="200" />
            </el-table>
            
            <!-- 修复：使用数字类型而不是字符串 -->
            <div class="statistics-row">
              <el-card shadow="never" class="statistics-card">
                <el-statistic
                  title="总计费用"
                  :value="totalAmountNum"
                  :precision="2"
                  prefix="¥"
                />
              </el-card>
              
              <el-card shadow="never" class="statistics-card">
                <el-statistic
                  title="总优惠金额"
                  :value="totalDiscountNum"
                  :precision="2"
                  prefix="¥"
                />
              </el-card>
              
              <el-card shadow="never" class="statistics-card">
                <el-statistic
                  title="记录总数"
                  :value="tollRecords.length"
                  suffix="条"
                />
              </el-card>
            </div>
          </el-card>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import Header from '@/components/Header.vue'
import Sidebar from '@/components/Sidebar.vue'
import { getTollRecords, getTollRecordsByDateRange } from '@/api/toll'
import { getAllVehicles } from '@/api/vehicle'

const vehicleList = ref([])
const tollRecords = ref([])
const loading = ref(false)

const queryForm = reactive({
  plateNumber: '',
  dateRange: []
})

// 修复：返回数字类型而不是字符串
const totalAmountNum = computed(() => {
  return tollRecords.value.reduce((sum, record) => {
    return sum + parseFloat(record.actualAmount || 0)
  }, 0)
})

// 新增：总优惠金额
const totalDiscountNum = computed(() => {
  return tollRecords.value.reduce((sum, record) => {
    return sum + parseFloat(record.discountAmount || 0)
  }, 0)
})

// 加载车辆列表
const loadVehicles = async () => {
  try {
    const res = await getAllVehicles()
    
    if (res && res.data) {
      vehicleList.value = res.data
      
      // 如果有车辆，自动选择第一个并查询
      if (res.data.length > 0) {
        queryForm.plateNumber = res.data[0].plateNumber
        handleQuery()
      } else {
        ElMessage.info('暂无车辆信息')
      }
    }
  } catch (error) {
    console.error('加载车辆列表失败', error)
    ElMessage.error('加载车辆列表失败：' + (error.message || '未知错误'))
  }
}

// 查询通行记录
const handleQuery = async () => {
  if (!queryForm.plateNumber) {
    ElMessage.warning('请选择车牌号')
    return
  }
  
  try {
    loading.value = true
    let res
    
    if (queryForm.dateRange && queryForm.dateRange.length === 2) {
      // 按日期范围查询
      res = await getTollRecordsByDateRange(
        queryForm.plateNumber,
        queryForm.dateRange[0],
        queryForm.dateRange[1]
      )
    } else {
      // 查询所有记录
      res = await getTollRecords(queryForm.plateNumber)
    }
    
    if (res && res.data) {
      tollRecords.value = res.data
      
      if (res.data.length === 0) {
        ElMessage.info('暂无通行记录')
      }
    }
  } catch (error) {
    console.error('查询通行记录失败', error)
    ElMessage.error('查询通行记录失败：' + (error.message || '未知错误'))
  } finally {
    loading.value = false
  }
}

// 重置查询
const handleReset = () => {
  queryForm.dateRange = []
  
  if (vehicleList.value.length > 0) {
    queryForm.plateNumber = vehicleList.value[0].plateNumber
  } else {
    queryForm.plateNumber = ''
  }
  
  handleQuery()
}

// 组件挂载时加载数据
onMounted(() => {
  console.log('TollRecord 组件已挂载')
  loadVehicles()
})
</script>

<style scoped>
.toll-record-container {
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
  font-size: 16px;
  font-weight: bold;
}

.search-form {
  margin-bottom: 20px;
}

/* 统计信息行 */
.statistics-row {
  margin-top: 20px;
  display: flex;
  gap: 20px;
}

.statistics-card {
  flex: 1;
  text-align: center;
}

:deep(.el-statistic__head) {
  font-size: 14px;
  color: #909399;
}

:deep(.el-statistic__content) {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
}

:deep(.el-table) {
  font-size: 14px;
}

:deep(.el-table th) {
  background-color: #f5f7fa;
}
</style>
