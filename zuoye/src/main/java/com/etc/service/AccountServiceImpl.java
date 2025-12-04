package com.etc.service;

import com.etc.dto.RechargeRequest;
import com.etc.entity.Account;
import com.etc.entity.RechargeRecord;
import com.etc.entity.User;
import com.etc.pattern.adapter.AlipayAdapter;
import com.etc.pattern.adapter.PaymentResponse;
import com.etc.pattern.adapter.UnifiedPaymentInterface;
import com.etc.pattern.adapter.WeChatPayAdapter;
import com.etc.repository.AccountRepository;
import com.etc.repository.RechargeRecordRepository;
import com.etc.repository.UserRepository;
import com.etc.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final RechargeRecordRepository rechargeRecordRepository;

    @Override
    public Account getAccountByUserId(Long userId) {
        return accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("账户不存在"));
    }

    @Override
    @Transactional
    public Account createAccount(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Account account = new Account();
        account.setUser(user);
        account.setAccountNo("ACC" + System.currentTimeMillis());
        account.setBalance(BigDecimal.ZERO);
        account.setStatus((byte) 1);

        account = accountRepository.save(account);
        log.info("创建账户成功: {}", account.getAccountNo());

        return account;
    }

    @Override
    @Transactional
    public void recharge(RechargeRequest request) {
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("账户不存在"));

        // 使用适配器模式调用第三方支付
        UnifiedPaymentInterface payment = switch (request.getPaymentMethod().toUpperCase()) {
            case "WECHAT" -> new WeChatPayAdapter();
            case "ALIPAY" -> new AlipayAdapter();
            default -> throw new IllegalArgumentException("不支持的支付方式");
        };

        PaymentResponse response = payment.charge(
                "RECHARGE" + UUID.randomUUID(),
                request.getAmount(),
                account.getUser().getId().toString()
        );

        if (!response.isSuccess()) {
            throw new RuntimeException("支付失败: " + response.getMessage());
        }

        // 创建充值记录
        RechargeRecord record = new RechargeRecord();
        record.setAccount(account);
        record.setAmount(request.getAmount());
        record.setPaymentMethod(request.getPaymentMethod());
        record.setPaymentNo(response.getTransactionId());
        record.setStatus((byte) 1); // 成功
        rechargeRecordRepository.save(record);

        // 更新账户余额
        account.setBalance(account.getBalance().add(request.getAmount()));
        accountRepository.save(account);

        log.info("充值成功: 账户={}, 金额={}元, 余额={}元",
                account.getAccountNo(), request.getAmount(), account.getBalance());
    }

    @Override
    @Transactional
    public void deduct(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("账户不存在"));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("余额不足");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        log.info("扣费成功: 账户={}, 金额={}元, 余额={}元",
                account.getAccountNo(), amount, account.getBalance());
    }

    @Override
    public BigDecimal getBalance(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("账户不存在"));
        return account.getBalance();
    }
}
