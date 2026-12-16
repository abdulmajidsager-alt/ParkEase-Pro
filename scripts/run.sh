#!/usr/bin/env sh
set -eu
mvn clean package
exec java -jar target/parkease-pro-2.0.0.jar
