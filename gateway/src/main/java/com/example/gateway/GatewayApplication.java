package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

	@Bean
	public RouteLocator routelocatorConfig(RouteLocatorBuilder builder) {
		return builder.routes().route(
				r -> r.path("/bookslots/accountService/**")
						.filters(f -> f.rewritePath("/bookslots/accountService/(?<segment>.*)", "/${segment}").addResponseHeader("timestamp", LocalDateTime.now().toString()).addRequestHeader("requestheaderkey", "this is the request header value"))
						.uri("lb://ACCOUNTS")
		).route(
				r -> r.path("/bookslots/bookingService/**")
						.filters(f -> f.rewritePath("/bookslots/bookingService/(?<segment>.*)", "/${segment}"))
						.uri("lb://BOOKING")
		).build();
	}
}

