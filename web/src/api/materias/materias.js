import request from '../../utils/request'

export function queryMateriasTable(params) {
  return request({ url: '/api/sys/materias/table', method: 'get', params })
}

export function saveMateria(data) {
  return request({ url: '/api/sys/materias/save', method: 'post', data })
}

export function deleteMateria(codmat) {
  return request({ url: `/api/sys/materias/delete/${codmat}`, method: 'post' })
}

export function enableMateria(codmat) {
  return request({ url: `/api/sys/materias/enable/${codmat}`, method: 'post' })
}