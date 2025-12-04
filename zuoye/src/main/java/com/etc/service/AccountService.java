package com.etc.service;

import com.etc.dto.RechargeRequest;
import com.etc.entity.Account;
import java.math.BigDecimal;

public interface AccountService {
    Account getAccountByUserId(Long userId);
    Account createAccount(Long userId);
    void recharge(RechargeRequest request);
    void deduct(Long accountId, BigDecimal amount);
    BigDecimal getBalance(Long accountId);
}
