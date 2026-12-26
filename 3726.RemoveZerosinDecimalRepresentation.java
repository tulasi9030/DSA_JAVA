class Solution 
{
    public long removeZeros(long n) 
    {
        // String s = String.valueOf(n);
        // s=s.replace("0","");
        // long t = Long.parseLong(s);
        // return t;
        long result=0;
        long place =1;
        while(n!=0)
        {
            long i = n%10;
            if(i!=0)
            {
                result += i*place;
                place*=10;
            }
            n = n/10;
        }
        return result;
    }
}
