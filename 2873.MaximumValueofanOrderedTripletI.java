class Solution 
{
    public long maximumTripletValue(int[] nums) 
    {
        long result =0;
          for(int i=0;i<nums.length-2;i++)
          {
            for(int j=i+1;j<nums.length-1;j++)
            {
                for(int k=j+1;k<nums.length;k++)
                {
                    if( (i < j && j < k) )
                    {
                        result = Math.max(result, (long)(nums[i]-nums[j])*nums[k]);
                    }
                }
            }
          }  
          return result;
    }
}
