package com.hackathon.test.controller;

import com.hackathon.test.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long from,
                           @RequestParam Long to,
                           @RequestParam BigDecimal amount) {
        try {
            walletService.transferMoney(from, to, amount);
            return "Chuyển tiền thành công!";
        } catch (Exception e) {
            // Khi có lỗi, hệ thống đã rollback nhờ @Transactional ở Service
            // Chúng ta ghi log và báo lỗi về cho người dùng
            walletService.saveSystemLog("Lỗi chuyển tiền: " + e.getMessage());
            return "Giao dịch thất bại: " + e.getMessage();
        }
    }
}