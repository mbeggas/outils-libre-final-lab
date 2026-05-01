# Pricing Engine Project

A simple pricing engine built with Java, demonstrating TDD, SOLID principles, and Clean Architecture.

## Features

- Calculate totals for items with customer-specific discounts
- Support for VIP (20% discount) and Regular customers
- Clean architecture with separation of concerns
- Strategy pattern for discount logic
- Comprehensive unit tests

## Architecture

- **PricingRequest**: Input data object
- **PricingEngine**: Core business logic
- **DiscountStrategy**: Interface for discount calculations
- **Invoice**: Output data object
- **InvoicePrinter**: Presentation layer

## Running

Use Maven to compile and test:

```bash
mvn compile
mvn test
```

Run the demo:

```bash
mvn exec:java -Dexec.mainClass="PricingApp"
```

## Development

This project follows TDD practices with Conventional Commits.
