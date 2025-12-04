<template>
  <div class="vehicle-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>车辆管理</span>
          <el-button type="primary" @click="handleAdd">添加车辆</el-button>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="车牌号">
          <el-input v-model="searchForm.plateNo" placeholder="请输入车牌号" clearable />
        </el-form-item>
        <el-form-item label="车辆类型">
          <el-select v-model="searchForm.vehicleType" placeholder="请选择类型" clearable>
            <el-option label="小型客车" value="1" />
            <el-option label="大型客车" value="2" />
            <el-option label="货车" value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 表格 -->
      <el-table :data="tableData" border stripe>
        <el-table-column prop="plateNo" label="车牌号" width="150" />
        <el-table-column prop="vehicleType" label="车辆类型" width="120">
          <template #default="{ row }">
            <span v-if="row.vehicleType === 1">小型客车</span>
            <span v-else-if="row.vehicleType === 2">大型客车</span>
            <span v-else-if="row.vehicleType === 3">货车</span>
            <span v-else>未知</span>
          </template>
        </el-table-column>
        <el-table-column prop="ownerName" label="车主姓名" width="120" />
        <el-table-column prop="ownerPhone" label="联系电话" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="success">正常</el-tag>
            <el-tag v-else type="danger">停用</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button type="primary" size="small" link @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button type="danger" size="small" link @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-model:current-page="pagination.page"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>

    <!-- 添加/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="vehicleForm" label-width="100px">
        <el-form-item label="车牌号" required>
          <el-input v-model="vehicleForm.plateNo" placeholder="请输入车牌号" />
        </el-form-item>
        <el-form-item label="车辆类型" required>
          <el-select v-model="vehicleForm.vehicleType" placeholder="请选择类型">
            <el-option label="小型客车" :value="1" />
            <el-option label="大型客车" :value="2" />
            <el-option label="货车" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="车主姓名" required>
          <el-input v-model="vehicleForm.ownerName" placeholder="请输入车主姓名" />
        </el-form-item>
        <el-form-item label="联系电话" required>
          <el-input v-model="vehicleForm.ownerPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="vehicleForm.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="0">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// import vehicleApi from '@/api/vehicle'

// 搜索表单
const searchForm = reactive({
  plateNo: '',
  vehicleType: null
})

// 表格数据
const tableData = ref([])

// 分页
const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

// 对话框
const dialogVisible = ref(false)
const dialogTitle = computed(() => vehicleForm.id ? '编辑车辆' : '添加车辆')
const vehicleForm = reactive({
  id: null,
  plateNo: '',
  vehicleType: 1,
  ownerName: '',
  ownerPhone: '',
  status: 1
})

// 加载数据
const loadData = async () => {
  try {
    // TODO: 调用后端 API
    // const response = await vehicleApi.getList({
    //   ...searchForm,
    //   page: pagination.page,
    //   size: pagination.size
    // })
    
    // 模拟数据
    tableData.value = [
      {
        id: 1,
        plateNo: '京A12345',
        vehicleType: 1,
        ownerName: '张三',
        ownerPhone: '13800138000',
        status: 1,
        createTime: '2025-01-01 10:00:00'
      },
      {
        id: 2,
        plateNo: '京B67890',
        vehicleType: 2,
        ownerName: '李四',
        ownerPhone: '13900139000',
        status: 1,
        createTime: '2025-01-02 11:00:00'
      }
    ]
    pagination.total = 2
    
  } catch (error) {
    console.error('加载失败', error)
    ElMessage.error('加载失败')
  }
}

// 搜索
const handleSearch = () => {
  pagination.page = 1
  loadData()
}

// 重置
const handleReset = () => {
  searchForm.plateNo = ''
  searchForm.vehicleType = null
  handleSearch()
}

// 添加
const handleAdd = () => {
  Object.assign(vehicleForm, {
    id: null,
    plateNo: '',
    vehicleType: 1,
    ownerName: '',
    ownerPhone: '',
    status: 1
  })
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row) => {
  Object.assign(vehicleForm, row)
  dialogVisible.value = true
}

// 删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这辆车吗？', '提示', {
      type: 'warning'
    })
    
    // TODO: 调用后端 API
    // await vehicleApi.delete(row.id)
    
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败', error)
      ElMessage.error('删除失败')
    }
  }
}

// 提交
const handleSubmit = async () => {
  try {
    // TODO: 调用后端 API
    // if (vehicleForm.id) {
    //   await vehicleApi.update(vehicleForm)
    // } else {
    //   await vehicleApi.add(vehicleForm)
    // }
    
    ElMessage.success(vehicleForm.id ? '修改成功' : '添加成功')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error('提交失败', error)
    ElMessage.error('提交失败')
  }
}

// 分页
const handleSizeChange = (size) => {
  pagination.size = size
  loadData()
}

const handleCurrentChange = (page) => {
  pagination.page = page
  loadData()
}

// 初始化
onMounted(() => {
  loadData()
})
</script>

<style scoped>
.vehicle-manage {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.el-pagination {
  margin-top: 20px;
  justify-content: flex-end;
}
</style>
