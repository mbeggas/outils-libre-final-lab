import subprocess

def test_application_output():

    result = subprocess.run(
        ["gradlew.bat", "run"],
        capture_output=True,
        text=True
    )

    output = result.stdout

    assert "Subtotal: 250.0" in output
    assert "Discount: 25.0" in output
    assert "Tax: 42.75" in output
    assert "Final Price: 267.75" in output

    print("Integration test passed successfully!")

test_application_output() 