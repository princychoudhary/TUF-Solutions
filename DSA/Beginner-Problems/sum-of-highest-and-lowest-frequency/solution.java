import java.util.HashMap;
import java.util.Map;

class Solution {
    public int sumHighestAndLowestFrequency(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        // Find highest and lowest frequency
        for (int freq : map.values()) {

            max = Math.max(max, freq);
            min = Math.min(min, freq);
        }

        return max + min;
    }
}