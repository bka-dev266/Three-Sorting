# Three Sorting Algorithms

This Java project provides implementations of three fundamental sorting algorithms:
- **Bubble Sort**: A simple sorting algorithm that repeatedly steps through the list, compares adjacent elements and swaps them if they are in the wrong order.
- **Merge Sort**: An efficient, stable, divide-and-conquer sorting algorithm that divides the unsorted list into *n* sublists, each containing one element, and then repeatedly merges sublists to produce new sorted sublists until there is only one sorted list remaining.
- **Quick Sort**: An efficient, divide-and-conquer sorting algorithm that selects a 'pivot' element from the array and partitions the other elements into two sub-arrays, according to whether they are less than or greater than the pivot.

## Project Structure

- `src/BubbleSort.java`: Implementation of Bubble Sort.
- `src/MergeSort.java`: Implementation of Merge Sort.
- `src/QuickSort.java`: Implementation of Quick Sort.
- `src/Main.java`: Point of entry for testing the sorting algorithms.

## Prerequisites

- Java Development Kit (JDK) 8 or higher.

## How to Run

Compile the Java files and run the `Main` class:

```bash
cd src
javac *.java
java Main
```
