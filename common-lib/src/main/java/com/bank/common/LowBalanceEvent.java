package com.bank.common;

import java.math.BigDecimal;

public record LowBalanceEvent(String accountId, BigDecimal balance) {}
