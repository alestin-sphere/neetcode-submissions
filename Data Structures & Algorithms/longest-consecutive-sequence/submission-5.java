class Solution {
    public int longestConsecutive(int[] nums) {
        final var seq = new HashSet<Integer>();

        for (var num : nums) {
            seq.add(num);
        }

        var count = 0;

        for (var num : seq) {
            if (seq.contains(num - 1)) {
                continue;
            }

            var length = 1;

            while (seq.contains(num + length)) {
                length++;
            }

            count = Math.max(length, count);
        }

        return count;
    }
}
