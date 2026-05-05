import json
import pathlib
import subprocess


ROOT = pathlib.Path(__file__).resolve().parents[1]
CLASS_DIR = ROOT / "build" / "classes" / "java" / "main"


def run_engine(prices, quantities, customer_type, discount_code):
    completed = subprocess.run(
        [
            "java",
            "-cp",
            str(CLASS_DIR),
            "com.lab.pricing.PricingEngineApp",
            prices,
            quantities,
            customer_type,
            discount_code,
        ],
        cwd=ROOT,
        text=True,
        capture_output=True,
        check=True,
    )
    return json.loads(completed.stdout)


def main():
    result = run_engine("100.00,50.00", "2,1", "VIP", "SAVE10")

    assert result["subtotal"] == 250.00
    assert result["discountAmount"] == 37.50
    assert result["tax"] == 17.00
    assert result["finalPrice"] == 229.50


if __name__ == "__main__":
    main()
