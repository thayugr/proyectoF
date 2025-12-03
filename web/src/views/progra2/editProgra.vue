<template>
  <el-dialog v-model="dialogVisible" :title="isEdit ? 'Modificar inscripción' : 'Nueva inscripción'" width="520px" :close-on-click-modal="false">
    <el-form :model="form" label-width="160px">
      <el-form-item label="Gestión (Año)">
        <el-input v-model.number="form.gestion" type="number" />
      </el-form-item>
      <el-form-item label="Materia">
        <el-select v-model="form.codmat" placeholder="Seleccione materia" filterable>
          <el-option v-for="m in materiasOpts" :key="m.codmat" :label="m.nombre" :value="m.codmat" />
        </el-select>
      </el-form-item>
      <el-form-item label="Paralelo">
        <el-select v-model="form.codp" placeholder="Seleccione paralelo" filterable>
          <el-option v-for="p in paralelosOpts" :key="p.codp" :label="p.nombre" :value="p.codp" />
        </el-select>
      </el-form-item>
      <el-form-item label="Login Alumno (username)">
        <el-input v-model="form.login" />
      </el-form-item>
    </el-form>
    <template #footer>
      <span style="display:inline-flex;gap:8px;">
        <el-button @click="emit('update:modelValue', false)">Cancelar</el-button>
        <el-popconfirm title="Confirmar guardado?" confirm-button-text="Si" cancel-button-text="No" @confirm="guardar">
          <template #reference>
            <el-button type="primary">Guardar</el-button>
          </template>
        </el-popconfirm>
      </span>
    </template>
  </el-dialog>
</template>

<script setup>
import { reactive, watch, computed, ref, onMounted } from 'vue'
import { successMsg, errorMsg } from '../../utils/message'
import { saveProgra, updateProgra } from '../../api/progra/progra'
import { queryMateriasTable } from '../../api/materias/materias'
import { queryParalelosTable } from '../../api/paralelos/paralelos'

const props = defineProps({ modelValue: Boolean, prograObj: Object })
const emit = defineEmits(['update:modelValue', 'close'])

const dialogVisible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const form = reactive({ codmat: null, codp: null, codpart: null, gestion: 2025, login: '' })
const materiasOpts = ref([])
const paralelosOpts = ref([])
const isEdit = ref(false)

onMounted(() => {
  queryMateriasTable({ size: 100 }).then(res => materiasOpts.value = res.data.records)
  queryParalelosTable({ size: 100, status: 1 }).then(res => paralelosOpts.value = res.data.records)
})

watch(() => props.prograObj, (val) => {
  if (val && val.codmat && val.codp) {
    isEdit.value = true
    form.codmat = val.codmat
    form.codp = val.codp
    form.codpart = val.codpart
    form.gestion = val.gestion
    form.login = val.login || val.alumno || ''
  } else {
    isEdit.value = false
    form.codmat = null
    form.codp = null
    form.codpart = null
    form.gestion = 2025
    form.login = ''
  }
})

const guardar = () => {
  if(!form.codmat || !form.codp || !form.login) return errorMsg('Todos los campos son obligatorios')
  const api = isEdit.value ? updateProgra : saveProgra
  api(form).then(res => {
    if(res.success) {
      successMsg(isEdit.value ? 'Inscripción modificada' : 'Inscripción guardada')
      emit('close')
    } else errorMsg(res.msg)
  })
}
</script>

