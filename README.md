# Dispatcher Service

This application provides the functionality for dispatching orders.

![event-broker-diagram](/diagram/event-broker.svg)
> [Order Service](https://github.com/solarbookshop/order-service) and Dispatcher Service communicate asynchronously and indirectly by producing and consuming events that are collected and distributed by an event broker (RabbitMQ).

![pack-label-functions](/diagram/pack-label.svg)
> The business logic for Dispatcher Service is implemented as a composition of two functions: pack and label.

![function-composition](/diagram/fun-composition.svg)
> You can combine functions with different input and output types and mix imperative and reactive types as well. Spring Cloud Function will transparently handle any type conversion.

## Useful Commands

| Gradle Command             | Description                                   |
|:---------------------------|:----------------------------------------------|
| `./gradlew bootRun`        | Run the application.                          |
| `./gradlew build`          | Build the application.                        |
| `./gradlew test`           | Run tests.                                    |
| `./gradlew bootJar`        | Package the application as a JAR.             |
| `./gradlew bootBuildImage` | Package the application as a container image. |

After building the application, you can also run it from the Java CLI:

```bash
java -jar build/libs/dispatcher-service-0.0.1-SNAPSHOT.jar
```
