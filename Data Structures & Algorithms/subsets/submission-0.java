class Solution {
    private List<List<Integer>> list = new ArrayList<>();
    private int[] nums;

    public List<List<Integer>> subsets(int[] nums) {
        this.nums = nums;
        var current = new ArrayList<Integer>();
        backtrack(0, current);
        return list;
    }

    private void backtrack(int index , List<Integer> current) {
        if (index == nums.length) {
            list.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[index]);
        backtrack(index + 1, current);
        current.remove(current.size() - 1);
        backtrack(index + 1, current);
    }
}
