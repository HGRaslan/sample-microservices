package com.bank.transfer.service;

import com.bank.common.BusinessException;
import com.bank.transfer.api.TransferRequest;
import com.bank.transfer.data.TransferRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LimitValidator {

    private final TransferRepository transferRepository;

    @Value("${transfer.daily-limit}")
    private BigDecimal dailyLimit;

    public void validate(TransferRequest request) {
        if (request.getFromAccount().equals(request.getToAccount())) {
            throw new BusinessException("SAME_ACCOUNT", "Choose two different accounts");
        }
        BigDecimal today = transferRepository.sumForDay(request.getFromAccount(), LocalDate.now());
        if (today.add(request.getAmount()).compareTo(dailyLimit) > 0) {
            throw new BusinessException("LIMIT_EXCEEDED", "The daily limit is " + dailyLimit);
        }
    }
}
