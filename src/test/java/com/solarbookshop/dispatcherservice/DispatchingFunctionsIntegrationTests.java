package com.solarbookshop.dispatcherservice;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.function.context.FunctionCatalog;
import org.springframework.cloud.function.context.test.FunctionalSpringBootTest;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.function.Function;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@FunctionalSpringBootTest
@Disabled("These test are necessary when using with functions alone (no bindings)")
class DispatchingFunctionsIntegrationTests {
  @Autowired
  private FunctionCatalog catalog;

  @Test
  void packOrder() {
    // Verify the pack function extracts the order id from the input message.
    Function<OrderAcceptedMessage, Long> pack = catalog.lookup(Function.class, "pack");
    long orderId = 121;
    assertThat(pack.apply(new OrderAcceptedMessage(orderId))).isEqualTo(orderId);
  }

  @Test
  void labelOrder() {
    // Verify the label function maps an order id to a dispatched message.
    Function<Flux<Long>, Flux<OrderDispatchedMessage>> label = catalog.lookup(Function.class, "label");
    Flux<Long> orderId = Flux.just(121L);

    // Assert the reactive output stream emits the expected dispatched message.
    StepVerifier.create(label.apply(orderId))
            .expectNextMatches(dispatchedOrder ->
                    dispatchedOrder.equals(new OrderDispatchedMessage(121L)))
            .verifyComplete();
  }

  @Test
  void packAndLabelOrder() {
    // Verify the composed function works end-to-end from accepted to dispatched.
    Function<OrderAcceptedMessage, Flux<OrderDispatchedMessage>> packAndLabel =
            catalog.lookup(Function.class, "pack|label");
    long orderId = 121;

    // Assert the composed pipeline emits the expected dispatched message.
    StepVerifier.create(packAndLabel.apply(new OrderAcceptedMessage(orderId)))
            .expectNextMatches(dispachedOrder ->
                    dispachedOrder.equals(new OrderDispatchedMessage(orderId)))
            .verifyComplete();
  }
}