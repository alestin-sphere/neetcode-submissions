class Solution {
    public int longestConsecutive(int[] nums) {
        final var set = new HashSet<Integer>();

        for (var num : nums) {
            set.add(num);
        }

        var longest = 0;

        for (var num : set) {
            if (set.contains(num - 1))
                continue;

            var length = 1;

            while (set.contains(num + length)) {
                length++;
            }

            longest = Math.max(length, longest);
        }

        return longest;
    }
}
