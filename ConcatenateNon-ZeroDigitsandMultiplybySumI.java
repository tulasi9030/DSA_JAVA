class Solution 
{
    public long sumAndMultiply(int n) 
    {
       int  temp=n;
       long sum=0,number = 0;
       while(temp!=0) 
       {
            int i = temp%10;
            if(i!=0)
            {
                sum+=i;
                number  = number*10 + i;
            }
            temp = temp/10;
       }    
       long t = number;
       number = 0;
       while(t!=0)
       {
            int i = (int)(t%10);
            number = number*10 + i;
            t = t/10;
       }
       return number*sum;
    }
}
