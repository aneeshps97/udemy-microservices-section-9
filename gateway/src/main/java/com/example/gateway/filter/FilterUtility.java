package com.example.gateway.filter;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Component
public class FilterUtility {
    public final String TRANSACTION_ID = "transactionId";
    public String getTransactionId(HttpHeaders requestHeaders){
        if(requestHeaders.get(TRANSACTION_ID) != null){
            //if in any request headers there is present transaction id then we will return that
            // otherwise we will just return null
            return requestHeaders.get(TRANSACTION_ID).stream().findFirst().orElse(null);
        }else {
            return null;
        }
    }

    public ServerWebExchange setTransactionId(ServerWebExchange exchange, String transactionId) {
        return exchange.mutate()
                .request(exchange.getRequest()
                        .mutate()
                        .header(TRANSACTION_ID, transactionId)
                        .build())
                .build();
    }
}
