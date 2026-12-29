package com.bank.common;

import java.math.BigDecimal;

public record TransferCompletedEvent(
        String transferId, String fromAccount, String toAccount, BigDecimal amount, String currency) {}
