package com.bank.account;

import java.math.BigDecimal;

public record AccountResponse(String id, String customerId, String status, BigDecimal balance) {}
