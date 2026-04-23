# Pricing & Discount Engine

**Student:** mouna-se  
**Lab:** Refactoring + Gradle + Testing

## How to run tests

### Java unit tests
./gradlew test

### Python integration tests
python -m pytest test_pricing.py -v

## Project architecture after refactoring

- PricingEngine – main entry point
- OrderCalculator – calculates subtotal
- DiscountService – applies discount codes and VIP discount
- TaxService – calculates 15% tax
- PriceResult – DTO for output

## Original bad code
The original poorly designed code is available in:  
`app/src/main/java/com/lab/pricing/PricingEngine_bad.java`

## Commits timeline

1. feat: add bad-design starter code for PricingEngine
2. test: add initial JUnit tests for PricingEngine
3. refactor: separate concerns into services
4. test: add Python integration tests
5. docs: finalize README
