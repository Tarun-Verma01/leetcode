class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];

        Map<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            mp.put(nums[i],i);
        }

        for(int i=0;i<nums.length;i++)
        {
            int need = target-nums[i];
            if(mp.containsKey(need) && mp.get(need)!=i)
            {
                arr[0] = i;
                arr[1] = mp.get(need);
            }
        }
        return arr;
        
    }
}