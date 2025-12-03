<template>
  <q-dialog v-model="dialogVisible" persistent>
    <q-card style="min-width: 400px">
      <q-card-section>
        <div class="text-h6">{{ form.isNew ? 'Nueva Materia' : 'Editar Materia' }}</div>
      </q-card-section>

      <q-card-section>
        <q-form class="q-gutter-md">
          <q-input 
            filled 
            v-model="form.codmat" 
            label="Código (Ej: SIS-101)" 
            :readonly="!form.isNew" 
            :rules="[val => !!val || 'Requerido']" 
          />
          
          <q-input 
            filled 
            v-model="form.nombre" 
            label="Nombre Materia" 
            :rules="[val => !!val || 'Requerido']" 
          />

          <q-select
            filled
            v-model="form.codn"
            :options="nivelesOptions"
            option-value="codn"
            option-label="nombre"
            label="Seleccione Nivel"
            emit-value
            map-options
            :rules="[val => !!val || 'Debe seleccionar un nivel']"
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
import { saveMateria } from '../../api/materias/materias'
// Importamos la API de Niveles para llenar la lista
import { queryNivelesTable } from '../../api/niveles/niveles' 
import { successMsg, errorMsg } from '../../utils/message'

const props = defineProps({ modelValue: Boolean, materiaObj: Object })
const emit = defineEmits(['update:modelValue', 'close'])

const dialogVisible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const form = reactive({ codmat: '', nombre: '', estado: 1, codn: null, isNew: true })
const nivelesOptions = ref([]) // Aquí guardaremos la lista de niveles

// Función para cargar los niveles desde la BD
const cargarNiveles = () => {
  // Pedimos una página grande (ej: 100) para traer todos los niveles activos
  // Ojo: Lo ideal sería un endpoint 'list' sin paginación, pero este truco sirve
  queryNivelesTable({ size: 100, status: 1 }).then(res => {
    if (res.success) {
      nivelesOptions.value = res.data.records
    }
  })
}

// Cargar niveles al montar el componente o al abrir
onMounted(() => {
  cargarNiveles()
})

watch(() => props.materiaObj, (val) => {
  if (val && val.codmat) {
    Object.assign(form, val)
    form.isNew = false
  } else {
    form.codmat = ''
    form.nombre = ''
    form.estado = 1
    form.codn = null // Limpiar selección
    form.isNew = true
  }
  // Aseguramos recargar niveles al abrir por si creaste uno nuevo recién
  cargarNiveles() 
})

const guardar = () => {
  if (!form.codn) return errorMsg("Debe seleccionar un Nivel")

  saveMateria(form).then(res => {
    if (res.success) {
      successMsg('Guardado correctamente')
      emit('close')
    } else errorMsg(res.msg)
  })
}
</script>