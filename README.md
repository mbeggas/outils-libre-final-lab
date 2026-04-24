# Lab: Pricing & Discount Engine (Refactoring + Gradle + Testing)

## What this project includes
- A purposely messy starter class: `BadPricingEngine`.
- A simpler, refactored implementation: `PricingEngine`.
- A CLI entrypoint in `App`.
- JUnit tests + one Python integration test.

## Run

```bash
gradle test
python -m pytest tests/integration/test_pricing_engine.py
```

## Example

```bash
gradle -q run --args="VIP SAVE10 100x1 25x2"
```

Expected output:

```text
subtotal=150.00 discount=22.50 tax=10.20 final=137.70
```
