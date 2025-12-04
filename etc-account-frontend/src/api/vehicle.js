import request from '@/utils/request'

export function getVehicleInfo(plateNumber) {
  return request({
    url: `/vehicle/${plateNumber}`,
    method: 'get'
  })
}

export function getVehicleDetail(plateNumber) {
  return request({
    url: `/vehicle/${plateNumber}/detail`,
    method: 'get'
  })
}

export function getAllVehicles() {
  return request({
    url: '/vehicle',
    method: 'get'
  })
}

export function addVehicle(data) {
  return request({
    url: '/vehicle',
    method: 'post',
    data
  })
}

export function updateVehicle(id, data) {
  return request({
    url: `/vehicle/${id}`,
    method: 'put',
    data
  })
}

export function deleteVehicle(id) {
  return request({
    url: `/vehicle/${id}`,
    method: 'delete'
  })
}
