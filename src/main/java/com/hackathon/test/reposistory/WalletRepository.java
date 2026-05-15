package com.hackathon.test.reposistory;

import com.hackathon.test.model.Wallet;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

}
