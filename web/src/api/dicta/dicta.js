import request from '../../utils/request'

export function queryDictaTable(params) {
  return request({ url: '/api/sys/dicta/table', method: 'get', params })
}

export function saveDicta(data) {
  return request({ url: '/api/sys/dicta/save', method: 'post', data })
}

export function deleteDicta(data) {
  return request({ url: '/api/sys/dicta/delete', method: 'post', data })
}

export function updateDicta(data) {
  return request({ url: '/api/sys/dicta/update', method: 'post', data })
}
