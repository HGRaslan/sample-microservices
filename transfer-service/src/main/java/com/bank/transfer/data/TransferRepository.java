package com.bank.transfer.data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TransferRepository extends JpaRepository<Transfer, String> {

    List<Transfer> findByFromAccount(String fromAccount);

    @Query("select coalesce(sum(t.amount), 0) from Transfer t where t.fromAccount = :account and t.createdOn = :day")
    BigDecimal sumForDay(String account, LocalDate day);
}
