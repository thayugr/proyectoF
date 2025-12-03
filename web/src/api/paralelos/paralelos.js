import request from '../../utils/request'

export function queryParalelosTable(params){
    return request({
        url: '/api/sys/paralelos/table',
        method: 'get',
        params
    })
}

export function editParalelos(data){
    return request({
        url: '/api/sys/paralelos/edit',
        method: 'post',
        data
    })
}

export function deleteParalelo(codp){
    return request({
        url: '/api/sys/paralelos/delete',
        method: 'post',
        data: { codp }
    })
}

export function enableParalelo(codp){
    return request({
        url: '/api/sys/paralelos/enable',
        method: 'post',
        data: { codp }
    })
}