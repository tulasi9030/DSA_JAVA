class Solution 
{
    public int firstMissingPositive(int[] nums) 
    {
        Arrays.sort(nums);
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!set.contains(nums[i]) && nums[i]>0)
                set.add(nums[i]);
        }
        int i;
        for( i=1;i<=nums[nums.length-1];i++)
            if(!set.contains(i))
            {
                return i;
            }
        return i;
    }
}
