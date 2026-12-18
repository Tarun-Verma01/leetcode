class Solution {
    public void Set(int i,List<List<Integer>> result,List<Integer> current,int[] nums)
    {
        if(i==nums.length)
        {
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[i]);
        Set(i+1, result, current, nums);

        current.remove(current.size() - 1);
        Set(i+1, result, current, nums);

    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Set(0, result, current, nums);

        return result;
    }
}