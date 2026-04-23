import subprocess
import pytest
import os

def run_engine(prices, quantities, customer_type, discount_code="null"):
    # نستخدم مساراً مطلقاً لـ gradlew.bat
    gradlew_path = os.path.abspath("gradlew.bat")
    # نبني الأمر كسلسلة واحدة مع علامات تنصيص مناسبة
    # important: we need to escape the inner quotes
    args_str = f"{prices} {quantities} {customer_type} {discount_code}"
    cmd = f'"{gradlew_path}" run --args="{args_str}"'
    print(f"Running: {cmd}")
    result = subprocess.run(cmd, shell=True, capture_output=True, text=True, cwd=os.getcwd())
    # إذا كان stdout فارغاً، نستخدم stderr
    print("STDOUT:", repr(result.stdout))
    print("STDERR:", repr(result.stderr))
    if not result.stdout and result.stderr:
        # قد يكون الخرج في stderr (مثل رسائل Gradle)
        return result.stderr
    return result.stdout

def normalize_output(output):
    return output.replace(',', '.')

def test_regular_no_discount():
    output = run_engine("[100.0,50.0]", "[2,1]", "REGULAR")
    normalized = normalize_output(output)
    assert "287.50" in normalized

def test_vip_with_save20():
    output = run_engine("[100.0]", "[1]", "VIP", "SAVE20")
    normalized = normalize_output(output)
    assert "86.25" in normalized

def test_output_contains_all_fields():
    output = run_engine("[200.0]", "[1]", "REGULAR", "SAVE10")
    assert "Subtotal" in output
    assert "Discount" in output
    assert "Tax" in output
    assert "Final" in output

if __name__ == "__main__":
    pytest.main([__file__, "-v"])