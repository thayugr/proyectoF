<template>
  <q-layout view="hHh lpR fFf">
    <q-page-container>
      <div class="q-pa-md">
        <q-table
          title="Gestión de Niveles"
          :rows="state.tableData"
          :columns="columns"
          row-key="codn"
          :loading="loading"
          v-model:pagination="pagination"
          @request="onRequest"
        >
          <template v-slot:top-left>
            <q-btn color="primary" icon="add" label="Nuevo Nivel" @click="onEdit()" />
          </template>
          <template v-slot:top-right>
            <q-input borderless dense debounce="300" v-model="state.blurry" placeholder="Buscar">
              <template v-slot:append><q-icon name="search" @click="loadData" /></template>
            </q-input>
          </template>
          <template v-slot:body-cell-estado="props">
            <q-td :props="props" align="center">
              <q-chip :color="props.row.estado===1?'green':'red'" text-color="white" dense>{{ props.row.estado===1?'Activo':'Baja' }}</q-chip>
            </q-td>
          </template>
          <template v-slot:body-cell-actions="props">
            <q-td :props="props" align="center">
              <q-btn flat round color="primary" icon="edit" @click="onEdit(props.row)" />
              <q-btn v-if="props.row.estado===1" flat round color="negative" icon="delete" @click="onDelete(props.row)" />
              <q-btn v-if="props.row.estado===0" flat round color="positive" icon="restore" @click="onEnable(props.row)" />
            </q-td>
          </template>
        </q-table>
      </div>
      <editNivel v-model="showDialog" :nivel-obj="selectedNivel" @close="onCloseDialog" />
    </q-page-container>
  </q-layout>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { queryNivelesTable, deleteNivel, enableNivel } from '../../api/niveles/niveles'
import { successMsg, errorMsg } from '../../utils/message'
import { useQuasar } from 'quasar'
import editNivel from './editNivel.vue'

const $q = useQuasar()
const loading = ref(false)
const showDialog = ref(false)
const selectedNivel = ref(null)
const state = reactive({ blurry: '', tableData: [], total: 0 })
const pagination = ref({ page: 1, rowsPerPage: 10, rowsNumber: 0 })

const columns = [
  { name: 'codn', label: 'Código', field: 'codn', align: 'center', sortable: true },
  { name: 'nombre', label: 'Nombre Nivel', field: 'nombre', align: 'left' },
  { name: 'estado', label: 'Estado', field: 'estado', align: 'center' },
  { name: 'actions', label: 'Acciones', align: 'center' }
]

const loadData = () => {
  loading.value = true
  queryNivelesTable({ 
    blurry: state.blurry, 
    currentPage: pagination.value.page, 
    size: pagination.value.rowsPerPage 
  }).then(res => {
    state.tableData = res.data.records
    pagination.value.rowsNumber = res.data.total
    loading.value = false
  })
}

const onRequest = (props) => {
  pagination.value = props.pagination
  loadData()
}

const onEdit = (row) => {
  selectedNivel.value = row ? { ...row } : {}
  showDialog.value = true
}

const onCloseDialog = () => {
  showDialog.value = false
  loadData()
}

const onDelete = (row) => {
  $q.dialog({ title: 'Confirmar', message: '¿Dar de baja?', cancel: true }).onOk(() => {
    deleteNivel(row.codn).then(res => { if(res.success) { successMsg('Baja exitosa'); loadData() } })
  })
}

const onEnable = (row) => {
  enableNivel(row.codn).then(res => { if(res.success) { successMsg('Habilitado'); loadData() } })
}

onMounted(() => loadData())
</script>