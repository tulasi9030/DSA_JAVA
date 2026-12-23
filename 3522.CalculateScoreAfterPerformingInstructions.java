class Solution 
{
    public long calculateScore(String[] instructions, int[] values) 
    {
        boolean visited[] = new boolean[values.length];
        int n = values.length;
        int j=0;
        long score = 0;
        for (int i=0;i<n;i++)
        {
            if ((0<= j && j<= n-1) && !visited[j])
            {
                visited[j]=true;
                if(instructions[j].equals("jump"))
                {
                    j = j + values[j];
                }
                else if(instructions[j].equals("add"))
                {
                    score+=values[j++];
                }
            }
            else 
                break;
        }        
        return score;
    }
}
