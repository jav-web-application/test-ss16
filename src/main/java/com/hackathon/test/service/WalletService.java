package com.hackathon.test.service;

import com.hackathon.test.model.Wallet;
import com.hackathon.test.reposistory.TransactionHistoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionRepository;

    // 1. Hàm chuyển tiền với tính chất nguyên tử
    @Transactional // Đảm bảo Rollback khi có lỗi (Câu 1c)
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        // Lấy ví A và trừ tiền
        Wallet fromWallet = walletRepository.findById(fromWalletId).orElseThrow();
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);

        // b. Giả lập quăng lỗi ngay sau khi Ví A vừa bị trừ tiền
        if (true) {
            throw new RuntimeException("Sự cố mạng: Hệ thống vấp ngã!");
        }

        // Lấy ví B và cộng tiền
        Wallet toWallet = walletRepository.findById(toWalletId).orElseThrow();
        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(toWallet);
    }

    // 2. Hàm ghi Log hệ thống độc lập
    @Transactional(propagation = Propagation.REQUIRES_NEW) // Luôn tạo transaction mới (Câu 2b)
    public void saveSystemLog(String message) {
        // Logic lưu message vào bảng SystemLog trong Database
        System.out.println("Đã ghi log độc lập: " + message);
    }
}
