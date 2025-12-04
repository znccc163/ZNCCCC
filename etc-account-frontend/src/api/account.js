import request from '@/utils/request'

// 根据用户ID获取账户信息
export const getAccountByUserId = (userId) => {
  return request({
    url: `/account/user/${userId}`,  // ← 去掉前面的 /api
    method: 'get'
  })
}

// 充值
export const recharge = (data) => {
  return request({
    url: '/account/recharge',  // ← 去掉前面的 /api
    method: 'post',
    data
  })
}

// 获取充值记录
export const getRechargeRecords = (accountId) => {
  return request({
    url: `/account/${accountId}/recharge`,  // ← 去掉前面的 /api
    method: 'get'
  })
}

export default {
  getAccountByUserId,
  recharge,
  getRechargeRecords
}
