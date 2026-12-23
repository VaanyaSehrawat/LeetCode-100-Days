/*
Day 1 – 100 Days of LeetCode

Q001: Two Sum
LeetCode Problem: 1
Difficulty: Easy
Topic: Array, HashMap

Approach:
- Use a HashMap to store previously visited numbers and their indices.
- For each element, calculate its complement (target - nums[i]).
- Check if the complement already exists in the HashMap.
- If found, return the current index and the complement's index.
- Otherwise, store the current number and its index.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}