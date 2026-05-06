import os
import subprocess
import sys


def main():
    repo_root = os.path.dirname(os.path.abspath(__file__))
    gradlew = "gradlew.bat" if os.name == "nt" else "./gradlew"
    command = [gradlew, ":app:test"]

    try:
        subprocess.run(command, cwd=repo_root, check=True)
        print("Integration test passed: Gradle test task completed successfully.")
    except subprocess.CalledProcessError as e:
        print("Integration test failed.")
        sys.exit(e.returncode)


if __name__ == "__main__":
    main()
