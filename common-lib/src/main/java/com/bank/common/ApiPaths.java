package com.bank.common;

public final class ApiPaths {

    public static final String ACCOUNTS = "/api/v1/accounts";
    public static final String ACCOUNT_BY_ID = ACCOUNTS + "/{id}";
    public static final String ACCOUNT_CREDIT = ACCOUNT_BY_ID + "/credit";

    private ApiPaths() {}
}
