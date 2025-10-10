#!/bin/bash

mvn clean package 

RESULTS="results.csv"

rm -f $RESULTS

echo "algorithm,n,time,comparisons,maxDepth" > $RESULTS

ALGOS=("mergesort" "quicksort" "select" "closest")

SIZES=(1000 5000 10000 20000)

TRIALS=3

for algo in "${ALGOS[@]}"; do
    for n in "${SIZES[@]}"; do
        echo "Running $algo with n=$n ($TRIALS trials)..."
	java -jar target/divide-and-conquer-0.1-SNAPSHOT.jar $algo $n $TRIALS
    done
done

echo "Complete!!!"


