class Solution 
{
    public boolean isPalindrome(String s) 
    {
        String t="";
        String x = s.toLowerCase();
        for(int i=0;i<x.length();i++)
        {
            if(('a'<= x.charAt(i) && x.charAt(i)<='z') || ('0'<=x.charAt(i)) && x.charAt(i)<='9')
            {
                t+=x.charAt(i);
            }
            
        }    
        int left = 0,right = t.length()-1;
        while(left <= right)
        {
            if(t.charAt(left)!=t.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
