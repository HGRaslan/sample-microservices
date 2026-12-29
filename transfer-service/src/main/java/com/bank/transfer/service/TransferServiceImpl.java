package com.bank.transfer.service;

import com.bank.common.BusinessException;
import com.bank.transfer.api.TransferRequest;
import com.bank.transfer.api.TransferResponse;
import com.bank.transfer.client.AccountClient;
import com.bank.transfer.client.AmountRequest;
import com.bank.transfer.client.FeeClient;
import com.bank.transfer.data.Transfer;
import com.bank.transfer.data.TransferRepository;
import com.bank.transfer.messaging.TransferEventPublisher;
import feign.FeignException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    private final LimitValidator limitValidator;
    private final FeeClient feeClient;
    private final AccountClient accountClient;
    private final TransferRepository transferRepository;
    private final TransferEventPublisher eventPublisher;

    @Override
    public TransferResponse transfer(TransferRequest request) {
        limitValidator.validate(request);
        String id = UUID.randomUUID().toString();
        BigDecimal fee = feeClient.getFee(request.getCurrency(), request.getAmount());

        accountClient.debit(request.getFromAccount(), new AmountRequest(request.getAmount().add(fee), id));
        try {
            accountClient.credit(request.getToAccount(), new AmountRequest(request.getAmount(), id));
        } catch (FeignException e) {
            accountClient.credit(request.getFromAccount(), new AmountRequest(request.getAmount().add(fee), id));
            eventPublisher.publishFailed(id);
            throw new BusinessException("CREDIT_FAILED", "The money was returned to the sender");
        }

        Transfer transfer = transferRepository.save(Transfer.completed(id, request, fee));
        eventPublisher.publishCompleted(transfer);
        return toResponse(transfer);
    }

    @Override
    public TransferResponse get(String id) {
        return transferRepository
                .findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException("TRANSFER_NOT_FOUND", "No transfer " + id));
    }

    @Override
    public List<TransferResponse> history(String accountId) {
        return transferRepository.findByFromAccount(accountId).stream().map(this::toResponse).toList();
    }

    private TransferResponse toResponse(Transfer transfer) {
        return new TransferResponse(
                transfer.getId(), transfer.getStatus(), transfer.getAmount(), transfer.getFee());
    }
}
