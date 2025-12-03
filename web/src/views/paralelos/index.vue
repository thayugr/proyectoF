<template>
  <q-layout view="hHh lpR fFf">
    <q-page-container>
      <div class="q-pa-md">
        <q-table
          class="my-sticky-header-column-table"
          flat bordered
          title="Gestión de Paralelos"
          :rows="state.tableData"
          :columns="columns"
          row-key="codp"
          :loading="loading"
          v-model:pagination="pagination"
          @request="onRequest"
        >
          <template v-slot:top-left>
            <q-btn color="primary" icon="add" label="Nuevo Paralelo" @click="onEdit()" />
          </template>

          <template v-slot:top-right>
            <div class="row q-gutter-sm items-center">
              <q-btn-toggle
                v-model="state.statusFilter"
                toggle-color="primary"
                flat
                :options="[
                  {label: 'Todos', value: ''},
                  {label: 'Activos', value: '1'},
                  {label: 'Bajas', value: '0'}
                ]"
                @update:model-value="queryParalelosTableFun"
              />
              
              <q-input borderless dense debounce="300" v-model="state.blurry" placeholder="Buscar">
                <template v-slot:append>
                  <q-icon name="search" @click="queryParalelosTableFun" />
                </template>
              </q-input>
            </div>
          </template>

          <template v-slot:body-cell-actions="props">
            <q-td :props="props" align="center">
              <q-btn flat round color="primary" icon="edit" @click="onEdit(props.row)">
                <q-tooltip>Editar</q-tooltip>
              </q-btn>
              
              <q-btn v-if="props.row.estado === 1" flat round color="negative" icon="delete" @click="onDelete(props.row)">
                <q-tooltip>Dar de Baja</q-tooltip>
              </q-btn>
              
              <q-btn v-if="props.row.estado === 0" flat round color="positive" icon="restore" @click="onEnable(props.row)">
                <q-tooltip>Habilitar</q-tooltip>
              </q-btn>
            </q-td>
          </template>

          <template v-slot:body-cell-estado="props">
            <q-td :props="props" align="center">
              <q-chip :color="props.row.estado === 1 ? 'green' : 'red'" text-color="white" dense>
                {{ props.row.estado === 1 ? 'Activo' : 'Baja' }}
              </q-chip>
            </q-td>
          </template>

        </q-table>
      </div>

      <editParalelos
        v-model="paraleloDialogVisible"
        :paralelo-obj="state.selectedParalelo"
        @close="onDialogClose"
      />

    </q-page-container>
  </q-layout>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
// Asegúrate de que estas funciones existan en tu api/paralelos/paralelos.js
import { queryParalelosTable, deleteParalelo, enableParalelo } from '../../api/paralelos/paralelos'
import { errorMsg, successMsg } from '../../utils/message'
import { useQuasar } from 'quasar'
import editParalelos from './editParalelos.vue'

const $q = useQuasar()
const loading = ref(false)
const paraleloDialogVisible = ref(false)

const state = reactive({
  blurry: '',
  statusFilter: '1', // Por defecto mostrar activos
  tableData: [],
  selectedParalelo: null,
  current: 1,
  size: 10,
  total: 0
})

const pagination = ref({
  sortBy: 'desc',
  descending: false,
  page: 1,
  rowsPerPage: 10
})

const columns = [
  { name: 'codp', label: 'Código', field: 'codp', align: 'center', sortable: true },
  { name: 'nombre', label: 'Nombre', field: 'nombre', align: 'left', sortable: true },
  { name: 'estado', label: 'Estado', field: 'estado', align: 'center', sortable: true },
  { name: 'actions', label: 'Acciones', align: 'center' }
]

// Función de Carga (API)
const queryParalelosTableFun = () => {
  loading.value = true
  const params = {
    blurry: state.blurry,
    status: state.statusFilter === '' ? null : parseInt(state.statusFilter),
    size: pagination.value.rowsPerPage,
    currentPage: pagination.value.page
  }

  queryParalelosTable(params).then(res => {
    loading.value = false
    if (res.success) {
      state.tableData = res.data.records
      state.total = res.data.total
      pagination.value.rowsNumber = res.data.total
    } else {
      errorMsg(res.msg)
    }
  }).catch(() => {
    loading.value = false
  })
}

const onRequest = (props) => {
  pagination.value = props.pagination
  queryParalelosTableFun()
}

// Abrir Modal (Nuevo/Editar)
const onEdit = (row) => {
  state.selectedParalelo = row ? { ...row } : {}
  paraleloDialogVisible.value = true
}

const onDialogClose = () => {
  paraleloDialogVisible.value = false
  queryParalelosTableFun()
}

// Eliminar (Lógico)
const onDelete = (row) => {
  $q.dialog({
    title: 'Confirmar Baja',
    message: `¿Dar de baja el paralelo ${row.nombre}?`,
    cancel: true,
    persistent: true
  }).onOk(() => {
    deleteParalelo(row.codp).then(res => {
      if(res.success) { successMsg('Paralelo dado de baja'); queryParalelosTableFun(); }
      else { errorMsg(res.msg); }
    })
  })
}

// Habilitar
const onEnable = (row) => {
  $q.dialog({
    title: 'Habilitar',
    message: `¿Reactivar el paralelo ${row.nombre}?`,
    cancel: true,
    persistent: true
  }).onOk(() => {
    enableParalelo(row.codp).then(res => {
        if(res.success) { successMsg('Paralelo habilitado'); queryParalelosTableFun(); }
        else { errorMsg(res.msg); }
    })
  })
}

onMounted(() => {
  queryParalelosTableFun()
})
</script>