import request from '@/utils/request'

export function createInvoice(data) {
  return request({
    url: '/invoice',
    method: 'post',
    data
  })
}

export function getInvoice(id) {
  return request({
    url: `/invoice/${id}`,
    method: 'get'
  })
}

export function getInvoicesByUserId(userId) {
  return request({
    url: `/invoice/user/${userId}`,
    method: 'get'
  })
}

export function issueInvoice(id) {
  return request({
    url: `/invoice/${id}/issue`,
    method: 'post'
  })
}
