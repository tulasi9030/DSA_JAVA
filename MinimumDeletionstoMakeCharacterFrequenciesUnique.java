class Solution 
{
    public int minDeletions(String s) 
    {
        int delection=0;
        Set <Integer> usedfrequence = new HashSet<>();
        int arr[] = new int[26];//for all 26 alphbets , counts their frequences
        for(char ch : s.toCharArray())
        {
            arr[ch-'a']++;
        }
        for(int frequence : arr)
        {
            while(frequence > 0 && usedfrequence.contains(frequence))
            {
                frequence--;
                delection++;
            }
            usedfrequence.add(frequence);
        }
        return delection;
    }
}
