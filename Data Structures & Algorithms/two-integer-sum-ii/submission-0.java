class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        
        while (left < numbers.length - 1 && right >= 0) {
            int result = numbers[left] + numbers[right];

            if (result == target) {
                return new int[] {left + 1, right + 1};
            } else if (result > target) {
                right -= 1;
            } else if (result < target) {
                left += 1;
            }
        }

        return null;
    }
}
