# Lab 8: Sorting Algorithms

## Exercise 1 - Complexity Analysis

| Operation | Time Complexity |
| :--- | :---: |
| Merge Sort | O(n log n) |
| Examining consecutive groups | O(n) |

### Why is Merge Sort O(n log n)?
Merge Sort repeatedly divides the array into two halves until each subarray has one element, creating `log₂ n` levels of recursion. At every level, the merge step scans and combines all `n` elements in linear time (`O(n)`). Doing `O(n)` work across `O(log n)` levels gives a total time complexity of `O(n log n)`.

### Why is examining the groups O(n)?
After the array is sorted, the loop checks each consecutive window of `m` packets from index `0` to `n - m`. Each step only calculates the difference between the last and first element of the window (`arr[i + m - 1] - arr[i]`) and updates the minimum in `O(1)` time. Because the loop runs `n - m + 1` times, the overall complexity is linear, `O(n)`.