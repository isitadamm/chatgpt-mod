$ErrorActionPreference = 'Stop'
if (-not (Get-Command java -ErrorAction SilentlyContinue)) { throw 'Java 21 is required. Install a Java 21 JDK, then rerun this script.' }
if (Get-Command gradle -ErrorAction SilentlyContinue) {
    gradle build
} elseif (Test-Path '.\gradlew.bat') {
    .\gradlew.bat build
} else {
    throw 'Gradle is required. Install Gradle 8.12+ or generate a Gradle wrapper with gradle wrapper, then rerun.'
}
