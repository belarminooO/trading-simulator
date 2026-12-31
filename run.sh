#!/bin/sh
# Compila e abre a aplicacao. Com "./run.sh test" corre os testes.
cd "$(dirname "$0")" || exit 1
mkdir -p out
javac -encoding UTF-8 -d out src/*.java test/*.java || exit 1

if [ "$1" = "test" ]; then
    java -cp out TradingTest
else
    java -cp out Main
fi
