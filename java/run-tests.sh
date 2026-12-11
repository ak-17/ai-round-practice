#!/bin/sh
# Compiles and runs the tests with only the JDK (17+). No Maven, no JUnit.
set -e
cd "$(dirname "$0")"
rm -rf out
javac --release 17 -d out $(find src -name '*.java')
java -cp out bank.TestRunner
