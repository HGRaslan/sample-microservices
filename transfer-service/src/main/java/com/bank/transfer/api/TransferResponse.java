package com.bank.transfer.api;

import java.math.BigDecimal;

public record TransferResponse(String id, String status, BigDecimal amount, BigDecimal fee) {}
