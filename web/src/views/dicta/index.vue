<template>
  <q-layout view="hHh lpR fFf">
    <q-page-container>
      <div class="q-pa-md">
        <q-table
          title="Asignación Materias - Profesor"
          :rows="state.tableData"
          :columns="columns"
          row-key="codmat"
          :loading="loading"
          v-model:pagination="pagination"
          @request="onRequest"
        >
          <template v-slot:top-left>
            <q-btn color="primary" icon="add" label="Nueva Asignación" @click="onEdit()" />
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
                @update:model-value="loadData"
              />
              <q-select dense outlined v-model="state.nivel" :options="nivelesOpts" option-value="codn" option-label="nombre" label="Nivel" emit-value map-options @update:model-value="loadData"/>
              <q-input borderless dense debounce="300" v-model="state.blurry" placeholder="Buscar Prof/Materia" @keyup.enter="loadData">
                <template v-slot:append><q-icon name="search" @click="loadData" /></template>
              </q-input>
            </div>
          </template>

          <template v-slot:body-cell-profesor="props">
            <q-td :props="props">
              <div class="row items-center q-gutter-xs">
                <q-icon :name="props.row.estado === 1 ? 'check_circle' : 'highlight_off'" :color="props.row.estado === 1 ? 'positive' : 'negative'" size="20px" />
                <span>{{ props.row.nombreProfesor }}</span>
              </div>
            </q-td>
          </template>

          <template v-slot:body-cell-actions="props">
            <q-td :props="props" align="center">
              <q-btn flat round color="primary" icon="edit" @click="onEdit(props.row)" />
              <q-btn flat round color="negative" icon="delete" @click="onDelete(props.row)" />
            </q-td>
          </template>
        </q-table>
      </div>
      <editDicta v-model="showDialog" :dicta-obj="state.selectedDicta" @close="onCloseDialog" />
    </q-page-container>
  </q-layout>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { queryDictaTable, deleteDicta } from '../../api/dicta/dicta'
import { successMsg } from '../../utils/message'
import { useQuasar } from 'quasar'
import editDicta from './editDicta.vue'
import { queryNivelesTable } from '../../api/niveles/niveles'

const $q = useQuasar()
const loading = ref(false)
const showDialog = ref(false)
const state = reactive({ blurry: '', tableData: [], total: 0, statusFilter: '', nivel: null, selectedDicta: null })
const pagination = ref({ page: 1, rowsPerPage: 10, rowsNumber: 0 })
const nivelesOpts = ref([])

const columns = [
  { name: 'gestion', label: 'Gestión', field: 'gestion', align: 'center' },
  { name: 'materia', label: 'Materia', field: 'nombreMateria', align: 'left' },
  { name: 'paralelo', label: 'Paralelo', field: 'nombreParalelo', align: 'center' },
  { name: 'profesor', label: 'Profesor', field: 'nombreProfesor', align: 'left' },
  { name: 'actions', label: 'Acciones', align: 'center' }
]

const loadData = () => {
  loading.value = true
  queryDictaTable({ 
    blurry: state.blurry, 
    currentPage: pagination.value.page, 
    size: pagination.value.rowsPerPage,
    nivel: state.nivel,
    status: state.statusFilter ? Number(state.statusFilter) : undefined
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

const onCloseDialog = () => {
  showDialog.value = false
  loadData()
}

const onDelete = (row) => {
  $q.dialog({ title: 'Confirmar', message: '¿Eliminar asignación?', cancel: true }).onOk(() => {
    deleteDicta(row).then(res => { if(res.success) { successMsg('Eliminado'); loadData() } })
  })
}

const onEdit = (row) => {
  state.selectedDicta = row ? { ...row } : null
  showDialog.value = true
}

onMounted(() => {
  queryNivelesTable({ size: 100 }).then(res => nivelesOpts.value = res.data.records)
  loadData()
})
</script>
