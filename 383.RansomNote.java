class Solution 
{
    public boolean canConstruct(String ransomNote, String magazine) 
    {
        if(ransomNote.length()>magazine.length())  return false;
        else 
        {
            HashMap<Character,Integer> map1 =new HashMap<>();
            HashMap<Character,Integer> map2 = new HashMap<>();
            for(int i=0;i<ransomNote.length();i++)
            {
                if(!map1.containsKey(ransomNote.charAt(i))) map1.put(ransomNote.charAt(i),1);
                else    map1.put(ransomNote.charAt(i),map1.get(ransomNote.charAt(i))+1);
            }
            for(int i=0;i<magazine.length();i++)
            {
                if(!map2.containsKey(magazine.charAt(i))) map2.put(magazine.charAt(i),1);
                else    map2.put(magazine.charAt(i),map2.get(magazine.charAt(i))+1);
            }
            for(char t : map1.keySet())
            {
                if(map2.containsKey(t))
                {
                    if(map2.get(t)<map1.get(t))
                    {
                        return false;
                    }
                }
                else 
                {
                    return false;
                }
            }
        }    
         return true;
    }
}
