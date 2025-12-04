import request from '@/utils/request'

export function processToll(data) {
  return request({
    url: '/toll/process',
    method: 'post',
    data
  })
}

export function getTollRecords(plateNumber) {
  return request({
    url: `/toll/records/${plateNumber}`,
    method: 'get'
  })
}

export function getTollRecordsByDateRange(plateNumber, startDate, endDate) {
  return request({
    url: `/toll/records/${plateNumber}/range`,
    method: 'get',
    params: { startDate, endDate }
  })
}
