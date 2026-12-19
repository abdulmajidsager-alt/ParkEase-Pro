$ErrorActionPreference = 'Stop'
Write-Host 'Running ParkEase Pro tests...'
mvn clean test
Write-Host 'Packaging executable JAR...'
mvn package
Write-Host 'Run with: java -jar target/parkease-pro-2.0.0.jar'
