<template>
  <q-dialog v-model="dialogVisible" persistent>
    <q-card style="min-width: 400px">
      <q-card-section>
        <div class="text-h6">{{ form.codp ? 'Editar Paralelo' : 'Nuevo Paralelo' }}</div>
      </q-card-section>

      <q-card-section>
        <q-form class="q-gutter-md">
          <q-input filled v-model="form.nombre" label="Nombre del Paralelo" :rules="[val => !!val || 'Requerido']" />
          
          <q-select
            filled
            v-model="form.estado"
            :options="[{label:'Activo', value:1}, {label:'Inactivo', value:0}]"
            label="Estado"
            emit-value
            map-options
          />
        </q-form>
      </q-card-section>

      <q-card-actions align="right">
        <q-btn flat label="Cancelar" color="negative" @click="cerrarDialogo" />
        <q-btn flat label="Guardar" color="primary" @click="guardar" />
      </q-card-actions>
    </q-card>
  </q-dialog>
</template>

<script setup>
import { reactive, watch, computed } from 'vue'
import { editParalelos } from '../../api/paralelos/paralelos'
import { successMsg, errorMsg } from '../../utils/message'

const props = defineProps({
  modelValue: { type: Boolean, default: false },
  paraleloObj: { type: Object, default: () => ({}) }
})

const emit = defineEmits(['update:modelValue', 'close'])

const dialogVisible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const form = reactive({
  codp: null,
  nombre: '',
  estado: 1
})

// Sincronizar datos al abrir
watch(() => props.paraleloObj, (val) => {
  if (val && val.codp) {
    Object.assign(form, val)
  } else {
    form.codp = null
    form.nombre = ''
    form.estado = 1
  }
})

const cerrarDialogo = () => {
  emit('update:modelValue', false)
}

const guardar = () => {
  if(!form.nombre) return errorMsg("El nombre es obligatorio")
  
  editParalelos(form).then(res => {
    if (res.success) {
      successMsg(form.codp ? 'Actualizado correctamente' : 'Creado correctamente')
      emit('close') // Esto recargará la tabla en el padre
    } else {
      errorMsg(res.msg)
    }
  })
}
</script>