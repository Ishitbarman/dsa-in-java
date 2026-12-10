# ☕ DSA in Java

My Data Structures & Algorithms practice in **Java**: 30 programs organised by topic, from arrays and sorting to bit manipulation and recursion.

## Topics

### 📦 Arrays
| Program | What it does |
|---|---|
| [linearsearch](Arrays/linearsearch.java) | Find an element by scanning the array |
| [binarysearch](Arrays/binarysearch.java) | Find an element in a sorted array in O(log n) |
| [largestele](Arrays/largestele.java) | Largest element in an array |
| [reversearray](Arrays/reversearray.java) | Reverse an array in place with two pointers |
| [pairsinarray](Arrays/pairsinarray.java) | Print all pairs |
| [subarray](Arrays/subarray.java) | Print all subarrays |
| [maxsubarrsum](Arrays/maxsubarrsum.java) | Maximum subarray sum with Kadane's algorithm (brute-force and prefix-sum versions kept as comments) |
| [buysellstock](Arrays/buysellstock.java) | Best time to buy and sell a stock |
| [rainwatertrap](Arrays/rainwatertrap.java) | Trapping rainwater with left-max / right-max arrays |

### 🔲 2D Arrays
| Program | What it does |
|---|---|
| [Matrix](TwoDArrays/Matrix.java) | Read a 3×3 matrix and search it |
| [spiralmatrix](TwoDArrays/spiralmatrix.java) | Print a matrix in spiral order |
| [diagonalsum](TwoDArrays/diagonalsum.java) | Sum of the primary and secondary diagonals |
| [searchsortedmatrix](TwoDArrays/searchsortedmatrix.java) | Staircase search in a row- and column-sorted matrix |

### 🔃 Sorting
| Program | What it does |
|---|---|
| [bubblesort](BasicSortingAlgorithms/bubblesort.java) | Bubble sort |
| [selectionsort](BasicSortingAlgorithms/selectionsort.java) | Selection sort |
| [insertionsort](BasicSortingAlgorithms/insertionsort.java) | Insertion sort |
| [countsort](BasicSortingAlgorithms/countsort.java) | Counting sort |
| [inbuiltsort](BasicSortingAlgorithms/inbuiltsort.java) | Sorting with the built-in `Arrays.sort` |

### 🔤 Strings
| Program | What it does |
|---|---|
| [palindrome](Strings/palindrome.java) | Check whether a string is a palindrome |
| [shortestpath](Strings/shortestpath.java) | Straight-line distance after following N/S/E/W directions |

### 💡 Bit Manipulation
| Program | What it does |
|---|---|
| [oddeven](Bitmanipulation/oddeven.java) | Odd or even using the last bit |
| [ithbit](Bitmanipulation/ithbit.java) | Get, set, clear and update the i-th bit; clear the last i bits or a range of bits |
| [poweroftwo](Bitmanipulation/poweroftwo.java) | Check for a power of two with `n & (n-1)` |
| [countsetbits](Bitmanipulation/countsetbits.java) | Count the 1-bits in a number |
| [fastexponentiation](Bitmanipulation/fastexponentiation.java) | Compute aⁿ in O(log n) |

### 🔁 Recursion
| Program | What it does |
|---|---|
| [printdecreasing](Recursion/printdecreasing.java) | Print n down to 1 |
| [printincreasing](Recursion/printincreasing.java) | Print 1 up to n |
| [factorial](Recursion/factorial.java) | n! |
| [sumofn](Recursion/sumofn.java) | Sum of the first n natural numbers |
| [fibonacci](Recursion/fibonacci.java) | n-th Fibonacci number |

## Run a Program

Requires **Java 11+**. From the repository root, run any file directly:

```bash
git clone https://github.com/Ishitbarman/dsa-in-java.git
cd dsa-in-java
java Arrays/rainwatertrap.java
java Bitmanipulation/fastexponentiation.java
```

`TwoDArrays/Matrix.java` reads nine numbers from the keyboard for its 3×3 matrix.
