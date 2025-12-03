import request from '../../utils/request'

export function queryPrograTable(params) {
  return request({ url: '/api/sys/progra/table', method: 'get', params })
}

export function saveProgra(data) {
  return request({ url: '/api/sys/progra/save', method: 'post', data })
}

export function updateProgra(data) {
  return request({ url: '/api/sys/progra/update', method: 'post', data })
}

export function deleteProgra(data) {
  return request({ url: '/api/sys/progra/delete', method: 'post', data })
}

