package com.solarbookshop.dispatcherservice;

import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

@Configuration
public class DispatchingFunctions {
  private static final Logger log = LoggerFactory.getLogger(DispatchingFunctions.class);

  @Bean
  public Function<OrderAcceptedMessage, Long> pack() {
    return orderAcceptedMessage -> {
      log.info("📦 The order with id {} has been packed.", orderAcceptedMessage.orderId());
      return orderAcceptedMessage.orderId();
    };
  }

  @Bean
  Function<Flux<Long>, Flux<OrderDispatchedMessage>> label() {
    return orderFlux -> orderFlux.map( orderId -> {
      log.info("🏷️ The order with id {} has been labelled.", orderId);
      return new OrderDispatchedMessage(orderId);
    });
  }
}
