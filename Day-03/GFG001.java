/*
Day 3 – 100 Days of Coding

GFG001: Missing in Array
Platform: GeeksforGeeks
Difficulty: Easy
Topic: Array, Mathematics, XOR

Approach:
- The array contains distinct numbers from 1 to n, with one number missing.
- Use XOR to find the missing number.
- XOR all numbers from 1 to n.
- XOR all elements present in the array.
- Since equal numbers cancel each other out (a ^ a = 0), the remaining value is the missing number.

Time Complexity: O(n)
Space Complexity: O(1)
*/


class Solution {
    int missingNum(int[] arr) {
        int n = arr.length + 1;
        int xor = 0;

        for (int i = 1; i <= n; i++) {
            xor ^= i;
        }

        for (int num : arr) {
            xor ^= num;
        }

        return xor;
    }
}
