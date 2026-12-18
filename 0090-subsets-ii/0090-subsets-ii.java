class Solution {
    public void solve(int i, List<List<Integer>> result, List<Integer> curr, int[] nums)
    {
        if(i==nums.length)
        {
            result.add(new ArrayList<>(curr));
            return;
        }

        //include
        curr.add(nums[i]);
        solve(i+1,result,curr,nums);

        //exclude
        curr.remove(curr.size()-1);

        while(i+1<nums.length && nums[i] == nums[i+1])
        {
            i++;
        }

        solve(i+1,result,curr,nums);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0,result,curr,nums);
        return result;
    }
}