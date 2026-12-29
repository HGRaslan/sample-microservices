package com.bank.transfer.client;

import java.math.BigDecimal;

public record AmountRequest(BigDecimal amount, String reference) {}
