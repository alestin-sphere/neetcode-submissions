class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        for (int left = 0, right = numbers.length - 1; left < right;) {
            var result = numbers[left] + numbers[right];

            if (result == target) {
                return new int[] { left + 1, right + 1 };
            } else if (result < target) {
                left++;
            } else {
                right--;
            }
        }

        return null;
    }
}
