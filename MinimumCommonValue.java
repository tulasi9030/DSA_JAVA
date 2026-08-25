class Solution 
{
    public int getCommon(int[] nums1, int[] nums2) 
    {
        // int min = Integer.MAX_VALUE,found = 0;
        // HashMap <Integer , Integer > map = new HashMap<>();
        // for(int number : nums1)
        //     map.put(number , map.getOrDefault(number,0)+1);
        // for(int number : nums2)
        // {
        //     if(map.containsKey(number)) 
        //     {
        //         min = Math.min(min,number);
        //         found = 1;
        //     }
        // }
        // if(found==0)    return -1;
        // return min; 
        int i = 0, j = 0;
       while (i < nums1.length && j < nums2.length) {
           if (nums1[i] == nums2[j]) return nums1[i];
           else if (nums1[i] < nums2[j]) i++;
           else j++;
       }
       return -1;      
    }
}
