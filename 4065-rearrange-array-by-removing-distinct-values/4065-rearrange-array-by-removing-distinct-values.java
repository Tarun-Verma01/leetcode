class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }

        while(!mp.isEmpty()) 
        {
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            for(Integer key:new ArrayList<>(mp.keySet()))
            {
                if(mp.get(key)!=0)
                {
                    pq.offer(key);
                    mp.put(key,mp.get(key) - 1);
                }
                else if(mp.get(key)==0)
                {
                    mp.remove(key);
                }
            }

            while(!pq.isEmpty())
            {
                Integer num = pq.poll();
                list.add(num);
            }
        }

        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) 
        {
            ans[i] = list.get(i);
        }
        return ans; 
    }
}