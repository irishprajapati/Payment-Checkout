# Java Checkout System

A modular Java application demonstrating dependency injection, interface-based design, and the strategy pattern for payment gateways and notification senders.

## Architecture

The project follows clean code principles with separation of concerns:

- **`model/`** — Core interfaces (`PaymentGateway`, `NotificationSender`) that define contracts
- **`model/impl/`** — Implementations of the interfaces:
  - `EsewaGateway` — Payment gateway that approves charges up to NPR 50,000
  - `FakePaymentGateway` — Configurable gateway that can succeed or fail for testing
  - `ConsoleNotificationSender` — Sends notifications to the console
  - `RecordingNotificationSender` — Records notifications for later retrieval (useful in testing)
- **`service/`** — `OrderService` orchestrates order placement by depending on abstractions (`PaymentGateway`, `NotificationSender`) via constructor injection
- **`app/`** — Entry point (`Main`) that wire dependencies and demonstrates the system

## Features

- Dependency injection through constructor injection
- Strategy pattern for swapping payment gateways and notification senders
- Configurable test double (`FakePaymentGateway`) for deterministic testing
- Console and recording notification implementations

## Getting Started

### Prerequisites

- Java JDK 17 or higher
- Apache Maven

### Building

```bash
mvn clean install
```

### Running

```bash
mvn exec:java
```

Or run the main class directly:

```bash
java -cp target/checkout-1.0.0 app.Main
```

## Project Structure

```
checkout/
├── app/              # Entry point application
├── model/            # Core interfaces
│   └── impl/         # Interface implementations
├── service/          # Business logic services
└── README.md         # This file
```

## Design Highlights

- `OrderService` depends on abstractions, not concretions — making it easy to swap implementations
- `FakePaymentGateway` enables testing edge cases (success/failure) without external dependencies
- `RecordingNotificationSender` captures sent messages for assertion in unit tests
- Interfaces are in the default `model` package; implementations live in `model.impl`