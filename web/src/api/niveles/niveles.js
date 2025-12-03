import request from '../../utils/request'

export function queryNivelesTable(params) {
  return request({ url: '/api/sys/niveles/table', method: 'get', params })
}

export function saveNivel(data) {
  return request({ url: '/api/sys/niveles/save', method: 'post', data })
}

export function deleteNivel(codn) {
  return request({ url: `/api/sys/niveles/delete/${codn}`, method: 'post' })
}

export function enableNivel(codn) {
  return request({ url: `/api/sys/niveles/enable/${codn}`, method: 'post' })
}