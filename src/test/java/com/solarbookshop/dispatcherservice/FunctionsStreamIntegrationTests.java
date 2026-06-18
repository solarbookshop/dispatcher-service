package com.solarbookshop.dispatcherservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.stream.binder.test.InputDestination;
import org.springframework.cloud.stream.binder.test.OutputDestination;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.integration.support.MessageBuilder;
import tools.jackson.databind.ObjectMapper;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@Import(TestChannelBinderConfiguration.class)
public class FunctionsStreamIntegrationTests {
  @Autowired
  private InputDestination input;

  @Autowired
  private OutputDestination output;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void whenOrderAcceptedThenDispatched() {
    // Arrange: create a sample accepted-order event.
    long orderId = 121;
    var inputMessage = MessageBuilder.withPayload(new OrderAcceptedMessage(orderId)).build();

    // Arrange: the expected result is a dispatched-order event for the same order.
    var expectedOutputMessage = MessageBuilder.withPayload(new OrderDispatchedMessage(orderId)).build();

    // Act: send the input event through the stream binder.
    input.send(inputMessage);

    // Assert: the function publishes the matching dispatched-order message.
    assertThat(objectMapper.readValue(output.receive().getPayload(), OrderDispatchedMessage.class))
            .isEqualTo(expectedOutputMessage.getPayload());
  }
}
