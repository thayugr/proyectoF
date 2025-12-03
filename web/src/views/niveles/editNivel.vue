<template>
  <q-dialog v-model="dialogVisible" persistent>
    <q-card style="min-width: 400px">
      <q-card-section>
        <div class="text-h6">{{ form.codn ? 'Editar Nivel' : 'Nuevo Nivel' }}</div>
      </q-card-section>
      <q-card-section>
        <q-form class="q-gutter-md">
          <q-input 
            filled 
            v-model="form.nombre" 
            label="Nombre del Nivel (Ej: 1er Año)" 
            :rules="[val => !!val || 'Requerido']" 
          />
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
        <q-btn flat label="Cancelar" color="negative" @click="emit('update:modelValue', false)" />
        <q-btn flat label="Guardar" color="primary" @click="guardar" />
      </q-card-actions>
    </q-card>
  </q-dialog>
</template>

<script setup>
import { reactive, watch, computed } from 'vue'
import { saveNivel } from '../../api/niveles/niveles'
import { successMsg, errorMsg } from '../../utils/message'

const props = defineProps({ modelValue: Boolean, nivelObj: Object })
const emit = defineEmits(['update:modelValue', 'close'])

const dialogVisible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const form = reactive({ codn: null, nombre: '', estado: 1 })

watch(() => props.nivelObj, (val) => {
  if (val && val.codn) {
    Object.assign(form, val)
  } else {
    form.codn = null
    form.nombre = ''
    form.estado = 1
  }
})

const guardar = () => {
  if(!form.nombre) return errorMsg("El nombre es obligatorio")
  
  saveNivel(form).then(res => {
    if (res.success) {
      successMsg('Guardado correctamente')
      emit('close')
    } else errorMsg(res.msg)
  })
}
</script>