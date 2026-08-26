class Solution 
{
    public List<Integer> powerfulIntegers(int x, int y, int bound) 
    {
        Set<Integer> set = new HashSet<>();
        int i = 0, j = 0;
        while (Math.pow(x, i) <= bound) 
        {
            j = 0;
            int power = (int) Math.pow(x, i);
            int power1;
            while ((power1 = (int) Math.pow(y, j)) + power <= bound) 
            {
                set.add(power + power1);
                j++;
                if (y == 1) break; 
            }
            i++;
            if (x == 1) break; 
        }
        return new ArrayList<>(set);
    }
}
