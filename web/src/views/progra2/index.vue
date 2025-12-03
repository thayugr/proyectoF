<template>
  <div style="padding:16px">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="state.blurry" placeholder="Buscar por materia o alumno" clearable style="max-width: 360px" @keyup.enter="getList" />
        <el-select v-model="state.nivel" placeholder="Nivel" clearable style="width: 200px" @change="getList">
          <el-option v-for="n in nivelesOpts" :key="n.codn" :label="n.nombre" :value="n.codn" />
        </el-select>
        <el-segmented v-model="state.statusFilter" :options="statusOptions" @change="getList" />
        <el-button type="primary" @click="getList">Buscar</el-button>
        <el-button type="success" @click="openNew">Nueva inscripción</el-button>
      </div>
    </div>

    <el-table :data="state.tableData" stripe style="width:100%" v-loading="loading">
      <el-table-column prop="gestion" label="Gestión" width="120" />
      <el-table-column prop="nombreMateria" label="Materia" min-width="220" />
      <el-table-column prop="alumno" label="Alumno" min-width="220">
        <template #default="scope">
          <div style="display:flex;align-items:center;gap:8px;">
            <el-tag :type="scope.row.estado ? 'success' : 'danger'">{{ scope.row.estado ? 'activo' : 'baja' }}</el-tag>
            <span>{{ scope.row.alumno }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="nombreParalelo" label="Paralelo" width="160" />
      <el-table-column label="Modificar" width="120" align="center">
        <template #default="scope">
          <el-tooltip content="Modificar inscripción" placement="top">
            <el-button type="primary" link @click="openEdit(scope.row)">
              <el-icon><Edit /></el-icon>
            </el-button>
          </el-tooltip>
        </template>
      </el-table-column>
      <el-table-column label="Eliminar" width="120" align="center">
        <template #default="scope">
          <el-popconfirm title="Confirmar eliminación?" confirm-button-text="Si" cancel-button-text="No" @confirm="onDelete(scope.row)">
            <template #reference>
              <el-button type="danger" link :disabled="!scope.row.estado">
                <el-icon><Delete /></el-icon>
              </el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <div style="margin-top:12px;display:flex;justify-content:flex-end;">
      <el-pagination
        background
        layout="prev, pager, next, sizes, total"
        :current-page="state.current"
        :page-size="state.size"
        :total="state.total"
        @current-change="onPage"
        @size-change="onSize"
        :page-sizes="[10,20,50]"
      />
    </div>

    <edit-progra v-model="dialogVisible" :progra-obj="state.selectedProgra" @close="onDialogClose" />
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { Edit, Delete } from '@element-plus/icons-vue'
import { errorMsg, successMsg } from '../../utils/message'
import { queryPrograTable, deleteProgra } from '../../api/progra/progra'
import { queryNivelesTable } from '../../api/niveles/niveles'
import EditProgra from './editProgra.vue'

const state = reactive({ blurry: '', tableData: [], total: 0, statusFilter: '', nivel: null, selectedProgra: null, current: 1, size: 10 })
const nivelesOpts = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const statusOptions = [
  { label: 'Todos', value: '' },
  { label: 'Activos', value: '1' },
  { label: 'Bajas', value: '0' }
]

const getList = () => {
  loading.value = true
  const params = {
    blurry: state.blurry,
    currentPage: state.current,
    size: state.size,
    nivel: state.nivel,
    status: state.statusFilter ? Number(state.statusFilter) : undefined
  }
  queryPrograTable(params).then(res => {
    loading.value = false
    if (res.success) {
      state.tableData = res.data.records
      state.total = res.data.total
    } else {
      errorMsg(res.msg)
    }
  }).catch(() => { loading.value = false })
}

const onPage = (page) => { state.current = page; getList() }
const onSize = (size) => { state.size = size; state.current = 1; getList() }

const onDelete = (row) => {
  deleteProgra({ codpart: row.codpart, codp: row.codp, codmat: row.codmat, gestion: row.gestion }).then(res => {
    if (res.success) { successMsg('Eliminado'); getList() } else { errorMsg(res.msg) }
  })
}

const openNew = () => { state.selectedProgra = null; dialogVisible.value = true }
const openEdit = (row) => { state.selectedProgra = row ? { ...row } : null; dialogVisible.value = true }
const onDialogClose = () => { dialogVisible.value = false; getList() }

onMounted(() => { queryNivelesTable({ size: 100 }).then(res => nivelesOpts.value = res.data.records); getList() })
</script>

<style scoped>
.toolbar { display:flex; gap:12px; align-items:center; margin:12px 0 20px; flex-wrap:wrap; justify-content: space-between; }
.filters { display:flex; gap:12px; align-items:center; flex-wrap:wrap; }
</style>

