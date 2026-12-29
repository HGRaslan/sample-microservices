package com.bank.account;

import com.bank.common.BusinessException;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private static final BigDecimal LOW_BALANCE = new BigDecimal("50");

    private final AccountRepository accountRepository;
    private final LowBalancePublisher lowBalancePublisher;

    public List<AccountResponse> findActive(String customerId) {
        return accountRepository.findActive(customerId).stream().map(this::toResponse).toList();
    }

    public AccountResponse get(String accountId) {
        return toResponse(load(accountId));
    }

    @Transactional
    public AccountResponse debit(String accountId, AmountRequest request) {
        Account account = loadActive(accountId);
        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BusinessException("INSUFFICIENT_BALANCE", "Not enough money in account " + accountId);
        }
        account.setBalance(account.getBalance().subtract(request.getAmount()));
        accountRepository.save(account);
        if (account.getBalance().compareTo(LOW_BALANCE) < 0) {
            lowBalancePublisher.publish(account);
        }
        return toResponse(account);
    }

    @Transactional
    public AccountResponse credit(String accountId, AmountRequest request) {
        Account account = loadActive(accountId);
        account.setBalance(account.getBalance().add(request.getAmount()));
        accountRepository.save(account);
        return toResponse(account);
    }

    private Account loadActive(String accountId) {
        Account account = load(accountId);
        if (!"ACTIVE".equals(account.getStatus())) {
            throw new BusinessException("ACCOUNT_NOT_ACTIVE", "Account is not active: " + accountId);
        }
        return account;
    }

    private Account load(String accountId) {
        return accountRepository
                .findById(accountId)
                .orElseThrow(() -> new BusinessException("ACCOUNT_NOT_FOUND", "No account " + accountId));
    }

    private AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(), account.getCustomerId(), account.getStatus(), account.getBalance());
    }
}
