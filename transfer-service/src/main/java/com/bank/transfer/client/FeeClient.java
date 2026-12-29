package com.bank.transfer.client;

import com.bank.common.BusinessException;
import com.bank.transfer.data.EsbRoute;
import com.bank.transfer.data.EsbRouteRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/** Asks the ESB for the fee. The address is in the database, so operations can change it without a release. */
@Component
@RequiredArgsConstructor
public class FeeClient {

    private final EsbRouteRepository esbRouteRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public BigDecimal getFee(String currency, BigDecimal amount) {
        String url = esbRouteRepository
                .findById("FEE")
                .map(EsbRoute::getUrl)
                .orElseThrow(() -> new BusinessException("FEE_ROUTE_MISSING", "No ESB route for fees"));
        return restTemplate.getForObject(url + "/fees/{currency}?amount={amount}", BigDecimal.class, currency, amount);
    }
}
