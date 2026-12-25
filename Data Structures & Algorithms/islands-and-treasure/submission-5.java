class Solution {
    int ROWS,COLS;
    Deque<int[]> dq = new ArrayDeque<>();
    public void islandsAndTreasure(int[][] grid) {
        ROWS=grid.length;
        COLS=grid[0].length;
        for(int r=0; r<ROWS;r++){
            for(int c=0; c<COLS;c++){
                if(grid[r][c]==0){
                    dq.offerLast(new int[]{r,c});
                }
            }
        }
        int dist=1;
        while(!dq.isEmpty()){
            int size=dq.size();
            while(size-->0){
                int[]cur = dq.pollFirst();
                fill(cur[0]+1,cur[1],grid,dist);
                fill(cur[0]-1,cur[1],grid,dist);
                fill(cur[0],cur[1]+1,grid,dist);
                fill(cur[0],cur[1]-1,grid,dist);
            }
            dist++;
        }
    }

    void fill(int r,int c,int[][] grid,int dist){
        if(r<0 || r>=ROWS || c<0 || c>=COLS ||
        grid[r][c]!=2147483647){
            return;
        }
        grid[r][c]=dist;
        dq.offerLast(new int[]{r,c});
    }
}
