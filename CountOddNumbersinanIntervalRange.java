class Solution 
{
    public int countOdds(int low, int high) 
    {
        return (high+1)/2 - low/2;
    }
}



//number of odd numbers in a range = odd number between 0 to high - odd numbers between 0 to low -1
