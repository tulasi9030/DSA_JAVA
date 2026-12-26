class Solution 
{
    public void gameOfLife(int[][] board) 
    {
        int temp[][] = new int[board.length][board[0].length];
        for(int i=0;i<board.length;i++)
            temp[i] = board[i].clone();
        for(int i=0;i<board.length;i++)
        {
            for(int j=0; j < board[i].length;j++)
            {
                int live = count_live(i,j,temp);
                if(board[i][j]==0)
                {
                    if(live == 3)   board[i][j]=1;
                }
                else
                {
                    if(live < 2)    board[i][j]=0;
                    else if(live>3)    board[i][j] = 0;
                }
            }
        }    
    }
    public int count_live(int r,int c,int[][] board)
    {
        int count =0;
        for(int i=r-1;i<=r+1;i++)
        {
            for(int j=c-1;j<=c+1;j++)
            {
                if(i>=0 && i<board.length && j>=0 && j<board[0].length)
                {
                    if((i!=r || j!=c) && board[i][j]==1)
                    count++;
                }
            }
        }
        return count;
    }
}
