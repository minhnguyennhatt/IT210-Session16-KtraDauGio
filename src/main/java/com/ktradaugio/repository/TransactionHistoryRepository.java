package com.ktradaugio.repository;

import com.ktradaugio.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {

//  Câu 3.1: Lấy danh sách biên lai phân trang của một ví cụ thể (theo mã ví - walletId)
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);
//  Câu 3.2: Lấy danh sách các biên lai có số tiền giao dịch lớn hơn mức truyền vào
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(@Param("amount") BigDecimal amount);
}
