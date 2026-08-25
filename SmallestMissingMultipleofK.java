class Solution 
{
    public int missingMultiple(int[] nums, int k) 
    {
        HashSet <Integer> set = new HashSet<>();
        for(int number : nums)
            set.add(number);
        int max = Collections.max(set);
        int product = 1,i = 1;
        while(product <= max)
        {
            product = k * i;
            if(!set.contains(product))  return product;
            i++;
        }
        return product;
    }
}
