package com.ktradaugio.service;

import com.ktradaugio.entity.Wallet;
import com.ktradaugio.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    // Câu 4.1: Chuyển tiền giữa hai ví
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        // Lấy ví A và trừ tiền
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nguồn"));
        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví đích"));

        // Kiểm tra số dư
        if (fromWallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Số dư không đủ");
        }

        // Trừ tiền ví A
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);

        // Giả lập lỗi
        throw new RuntimeException("Lỗi giả lập: hệ thống gặp sự cố sau khi trừ tiền ví A");

        /*
        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(toWallet);
        */
    }

    // Câu 4.2: Lưu log hệ thống
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("[SYSTEM LOG] " + message);
    }
}
