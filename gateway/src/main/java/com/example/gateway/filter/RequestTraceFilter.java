package com.example.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;


@Component
@Order(1)
@Slf4j
public class RequestTraceFilter implements GlobalFilter {
    @Autowired
    FilterUtility filterUtility;
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders requestHeaders = exchange.getRequest().getHeaders();
        if(isTransactionIdPresent(requestHeaders)){
            log.info("Transaction id ::{}", filterUtility.getTransactionId(requestHeaders));
        }else{
            String transactionId = generateTransactionId();
            exchange = filterUtility.setTransactionId(exchange,transactionId);
        }
        return chain.filter(exchange);
    }

    private boolean isTransactionIdPresent(HttpHeaders requestHeaders){
        if(filterUtility.getTransactionId(requestHeaders)!=null){
            return true;
        }else {
            return false;
        }
    }
    private String generateTransactionId(){
        return UUID.randomUUID().toString();
    }

}
