<template>
  <q-dialog v-model="dialogVisible" persistent>
    <q-card style="min-width: 500px">
      <q-card-section>
        <div class="text-h6">{{ isEdit ? 'Modificar Asignación' : 'Nueva Asignación' }}</div>
      </q-card-section>

      <q-card-section>
        <q-form class="q-gutter-md">
          
          <q-input filled type="number" v-model="form.gestion" label="Gestión (Año)" />

          <q-select
            filled v-model="form.codmat"
            :options="materiasOpts"
            option-value="codmat" option-label="nombre"
            label="Materia" emit-value map-options
          />

          <q-select
            filled v-model="form.codpar"
            :options="paralelosOpts"
            option-value="codp" option-label="nombre"
            label="Paralelo" emit-value map-options
          />

          <q-select
            filled v-model="form.ids"
            :options="profesoresOpts"
            option-value="idusuario" option-label="nombreCompleto"
            label="Profesor" emit-value map-options
          />

        </q-form>
      </q-card-section>

      <q-card-actions align="right">
        <q-btn flat label="Cancelar" color="negative" @click="emit('update:modelValue', false)" />
        <q-btn flat label="Guardar" color="primary" @click="guardar" />
      </q-card-actions>
    </q-card>
  </q-dialog>
</template>

<script setup>
import { reactive, watch, computed, ref, onMounted } from 'vue'
import { useQuasar } from 'quasar'
import { saveDicta, updateDicta } from '../../api/dicta/dicta'
import { successMsg, errorMsg } from '../../utils/message'
// Importar APIs de los otros módulos para llenar listas
import { queryMateriasTable } from '../../api/materias/materias'
import { queryParalelosTable } from '../../api/paralelos/paralelos'
import { pagePersonas } from '../../api/personal/personal' // Ojo: API de Personal

const props = defineProps({ modelValue: Boolean, dictaObj: Object })
const $q = useQuasar()
const emit = defineEmits(['update:modelValue', 'close'])

const dialogVisible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const form = reactive({ codmat: null, codpar: null, ids: null, gestion: 2025 })
const isEdit = ref(false)
const materiasOpts = ref([])
const paralelosOpts = ref([])
const profesoresOpts = ref([])

// Cargar listas
onMounted(() => {
  // Materias
  queryMateriasTable({ size: 100 }).then(res => materiasOpts.value = res.data.records)
  // Paralelos Activos
  queryParalelosTable({ size: 100, status: 1 }).then(res => paralelosOpts.value = res.data.records)
  // Profesores (Personal) - Filtramos en frontend o backend
  pagePersonas({ size: 100 }).then(res => {
      // Mapeamos para tener nombre completo bonito
      profesoresOpts.value = res.data.records.map(p => ({
          idusuario: p.idusuario,
          nombreCompleto: `${p.nombre} ${p.ap} ${p.am || ''}`
      }))
  })
})

const guardar = () => {
  if(!form.codmat || !form.codpar || !form.ids) return errorMsg("Todos los campos son obligatorios")
  const submit = () => {
    const api = isEdit.value ? updateDicta : saveDicta
    api(form).then(res => {
      if(res.success) {
          successMsg(isEdit.value ? 'Asignación modificada' : 'Asignado correctamente')
          emit('close')
      } else errorMsg(res.msg)
    })
  }
  // Confirmación previa
  $q.dialog({ title: 'Confirmar', message: isEdit.value ? '¿Modificar asignación?' : '¿Guardar nueva asignación?', cancel: true })
    .onOk(submit)
}
</script>
watch(() => props.dictaObj, (val) => {
  if (val && val.codmat && val.codpar) {
    isEdit.value = true
    form.codmat = val.codmat
    form.codpar = val.codpar
    form.ids = val.ids
    form.gestion = val.gestion
  } else {
    isEdit.value = false
    form.codmat = null
    form.codpar = null
    form.ids = null
    form.gestion = 2025
  }
})
