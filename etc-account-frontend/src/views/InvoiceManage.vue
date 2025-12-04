<template>
  <div class="invoice-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>发票管理</span>
          <el-button type="primary" @click="handleApply">申请发票</el-button>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="发票号">
          <el-input v-model="searchForm.invoiceNo" placeholder="请输入发票号" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="待审核" :value="0" />
            <el-option label="已开具" :value="1" />
            <el-option label="已拒绝" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 表格 -->
      <el-table :data="tableData" border stripe>
        <el-table-column prop="invoiceNo" label="发票号" width="180" />
        <el-table-column prop="amount" label="金额" width="120">
          <template #default="{ row }">
            ¥{{ row.amount }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 0" type="warning">待审核</el-tag>
            <el-tag v-else-if="row.status === 1" type="success">已开具</el-tag>
            <el-tag v-else type="danger">已拒绝</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="applyTime" label="申请时间" width="180" />
        <el-table-column prop="invoiceTime" label="开票时间" width="180" />
        <el-table-column label="操作" fixed="right" width="150">
          <template #default="{ row }">
            <el-button type="primary" size="small" link @click="handleView(row)">
              查看
            </el-button>
            <el-button v-if="row.status === 1" type="success" size="small" link @click="handleDownload(row)">
              下载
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

    <!-- 申请发票对话框 -->
    <el-dialog v-model="dialogVisible" title="申请发票" width="500px">
      <el-form :model="invoiceForm" label-width="100px">
        <el-form-item label="发票抬头">
          <el-input v-model="invoiceForm.title" placeholder="请输入发票抬头" />
        </el-form-item>
        <el-form-item label="税号">
          <el-input v-model="invoiceForm.taxNo" placeholder="请输入税号" />
        </el-form-item>
        <el-form-item label="发票金额">
          <el-input-number v-model="invoiceForm.amount" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="发票类型">
          <el-select v-model="invoiceForm.type" placeholder="请选择类型">
            <el-option label="电子发票" value="1" />
            <el-option label="纸质发票" value="2" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// import invoiceApi from '@/api/invoice'  // 如果有 API 文件

// 搜索表单
const searchForm = reactive({
  invoiceNo: '',
  status: null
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
const invoiceForm = reactive({
  title: '',
  taxNo: '',
  amount: 0,
  type: '1'
})

// 加载数据
const loadData = async () => {
  try {
    // TODO: 调用后端 API
    // const response = await invoiceApi.getList({
    //   ...searchForm,
    //   page: pagination.page,
    //   size: pagination.size
    // })
    
    // 模拟数据
    tableData.value = [
      {
        id: 1,
        invoiceNo: 'INV20250101001',
        amount: 100.00,
        status: 0,
        applyTime: '2025-01-01 10:00:00',
        invoiceTime: null
      },
      {
        id: 2,
        invoiceNo: 'INV20250101002',
        amount: 200.00,
        status: 1,
        applyTime: '2025-01-01 11:00:00',
        invoiceTime: '2025-01-02 10:00:00'
      }
    ]
    pagination.total = 2
    
    ElMessage.success('加载成功')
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
  searchForm.invoiceNo = ''
  searchForm.status = null
  handleSearch()
}

// 申请发票
const handleApply = () => {
  dialogVisible.value = true
}

// 提交申请
const handleSubmit = async () => {
  try {
    // TODO: 调用后端 API
    // await invoiceApi.apply(invoiceForm)
    
    ElMessage.success('申请成功')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error('申请失败', error)
    ElMessage.error('申请失败')
  }
}

// 查看详情
const handleView = (row) => {
  ElMessageBox.alert(`发票号：${row.invoiceNo}<br>金额：${row.amount}`, '发票详情', {
    dangerouslyUseHTMLString: true
  })
}

// 下载发票
const handleDownload = (row) => {
  ElMessage.success(`开始下载发票：${row.invoiceNo}`)
  // TODO: 实现下载逻辑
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
.invoice-manage {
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
