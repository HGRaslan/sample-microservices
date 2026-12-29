package com.bank.account;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AccountRepository extends JpaRepository<Account, String> {

    @Query("select a from Account a where a.customerId = :customerId and a.status = 'ACTIVE'")
    List<Account> findActive(String customerId);
}
