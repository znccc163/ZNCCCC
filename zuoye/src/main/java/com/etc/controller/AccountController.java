package com.etc.controller;

import com.etc.dto.RechargeRequest;
import com.etc.entity.Account;
import com.etc.service.AccountService;
import com.etc.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Slf4j
@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAccountByUserId(@PathVariable Long userId) {
        try {
            Account account = accountService.getAccountByUserId(userId);
            return ResponseUtil.success("查询成功", account);
        } catch (Exception e) {
            log.error("查询账户失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PostMapping("/create/{userId}")
    public ResponseEntity<?> createAccount(@PathVariable Long userId) {
        try {
            Account account = accountService.createAccount(userId);
            return ResponseUtil.success("创建成功", account);
        } catch (Exception e) {
            log.error("创建账户失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @PostMapping("/recharge")
    public ResponseEntity<?> recharge(@Valid @RequestBody RechargeRequest request) {
        try {
            accountService.recharge(request);
            return ResponseUtil.success("充值成功");
        } catch (Exception e) {
            log.error("充值失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<?> getBalance(@PathVariable Long accountId) {
        try {
            BigDecimal balance = accountService.getBalance(accountId);
            return ResponseUtil.success("查询成功", balance);
        } catch (Exception e) {
            log.error("查询余额失败", e);
            return ResponseUtil.error(e.getMessage());
        }
    }
}
