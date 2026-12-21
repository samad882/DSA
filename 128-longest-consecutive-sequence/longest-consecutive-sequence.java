class Solution {
    public int longestConsecutive(int[] nums) {
        
    Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int longest = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int streak = 1;

                while (set.contains(current + 1)) {
                    current++;
                    streak++;
                }

                if (streak > longest) {
                    longest = streak;
                }
            }
        }
        return longest;
    }
}