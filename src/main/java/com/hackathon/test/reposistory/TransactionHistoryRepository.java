package com.hackathon.test.reposistory;

import com.hackathon.test.model.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {

    // 1. Lấy danh sách phân trang theo Wallet ID (Method Query)
    Page<TransactionHistory> findAllByWalletId(Long walletId, Pageable pageable);

    // 2. Lọc giao dịch lớn hơn một giá trị (Custom Query - HQL)
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :minAmount")
    List<TransactionHistory> findLargeTransactions(@Param("minAmount") BigDecimal minAmount);
}
