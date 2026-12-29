package com.bank.transfer.data;

import com.bank.transfer.api.TransferRequest;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TRANSFER")
@Getter
@NoArgsConstructor
public class Transfer {

    @Id
    private String id;

    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    private BigDecimal fee;
    private String currency;
    private String status;
    private LocalDate createdOn;

    public static Transfer completed(String id, TransferRequest request, BigDecimal fee) {
        Transfer transfer = new Transfer();
        transfer.id = id;
        transfer.fromAccount = request.getFromAccount();
        transfer.toAccount = request.getToAccount();
        transfer.amount = request.getAmount();
        transfer.fee = fee;
        transfer.currency = request.getCurrency();
        transfer.status = "COMPLETED";
        transfer.createdOn = LocalDate.now();
        return transfer;
    }
}
