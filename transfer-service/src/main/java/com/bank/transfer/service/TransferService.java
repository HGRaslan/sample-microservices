package com.bank.transfer.service;

import com.bank.transfer.api.TransferRequest;
import com.bank.transfer.api.TransferResponse;
import java.util.List;

public interface TransferService {

    TransferResponse transfer(TransferRequest request);

    TransferResponse get(String id);

    List<TransferResponse> history(String accountId);
}
