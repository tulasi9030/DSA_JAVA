class Solution 
{
    public int singleNumber(int[] nums) 
    {
        HashMap <Integer ,Integer > map = new HashMap<>(nums.length);
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        Iterator <Integer> it = map.keySet().iterator();
        int ans = 0;
        while(it.hasNext())
        {
            int key = it.next();
            if(map.get(key)==1)
            {
                ans = key;
            }
        }
        
        return ans;
    }
}
