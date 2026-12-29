package com.bank.transfer.api;

import com.bank.transfer.service.TransferService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping("/api/v1/transfers")
    @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse create(@Valid @RequestBody TransferRequest request) {
        return transferService.transfer(request);
    }

    @GetMapping("/api/v1/transfers/{id}")
    public TransferResponse get(@PathVariable String id) {
        return transferService.get(id);
    }

    @GetMapping("/api/v1/accounts/{accountId}/transfers")
    public List<TransferResponse> history(@PathVariable String accountId) {
        return transferService.history(accountId);
    }
}
