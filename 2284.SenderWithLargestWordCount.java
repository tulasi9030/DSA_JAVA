class Solution 
{
    public String largestWordCount(String[] messages, String[] senders) 
    {
        HashMap <String,Integer> cross = new HashMap<>();
        for(int i=0;i<senders.length;i++)
        {
            int count = word_count(messages[i]);
            if(!cross.containsKey(senders[i]))
            {
                cross.put(senders[i],count);
            }
            else 
            {
                cross.put(senders[i],cross.get(senders[i]) + count);
            }
        }
        int max = Collections.max(cross.values());
        String x ="";
        int flag = 0;
        for(String s : cross.keySet())
        {
            if(cross.get(s)==max)
            {
                flag++;
                if(flag==1)
                {
                    x+=s;
                }
                else 
                {
                    if(s.compareTo(x)>0)
                    {
                        x=s;
                    }
                }
            }
        }
        return x;
    }
    public int  word_count(String s)
    {
        String words[] = s.split(" ");
        return words.length;
    }
}
