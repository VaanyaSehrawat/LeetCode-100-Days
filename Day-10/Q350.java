/*
Day 10 – 100 Days of LeetCode

Q350: Intersection of Two Arrays II
LeetCode Problem: 350
Difficulty: Easy
Topic: Array, HashMap

Approach:
- Create a HashMap to store each number from nums1 and its frequency.
- Traverse nums2 and check whether each number exists in the HashMap.
- If it exists, add it to the result and decrease its frequency.
- This ensures that duplicate elements are included only as many times
  as they appear in both arrays.
- Convert the result ArrayList into an integer array.

Time Complexity: O(n + m)
Space Complexity: O(min(n, m)) in the worst case for the frequency map
*/

import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) > 0) {
                result.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }
}