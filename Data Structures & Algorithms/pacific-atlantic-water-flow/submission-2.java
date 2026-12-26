class Solution {
    int ROWS, COLS;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        ROWS = heights.length;
        COLS = heights[0].length;
        HashSet<List<Integer>> pac = new HashSet<>();
        HashSet<List<Integer>> atl = new HashSet<>();
        for(int  c= 0;c<COLS;c++){
            dfs(0,c,heights,heights[0][c],pac);
            dfs(ROWS-1,c,heights,heights[ROWS-1][c],atl);
        }
        for(int r=0;r<ROWS;r++){
            dfs(r,0,heights,heights[r][0],pac);
            dfs(r,COLS-1,heights,heights[r][COLS-1],atl);
        }
        System.out.println(pac);
        System.out.println(atl);
        List<List<Integer>> res = new ArrayList<>();
        for(int r=0;r<ROWS;r++){
            for(int c = 0; c<COLS;c++){
                List<Integer> coords = List.of(r,c);
                if(pac.contains(coords) && atl.contains(coords)){
                    res.add(List.of(r,c));
                }
            }
        }
        return res;
    }

    void dfs(int r, int c, int[][] heights, int prevHeight,HashSet<List<Integer>> visited){
        List<Integer> coords = List.of(r,c);
        if(visited.contains(coords) ||
        r<0 || c<0 || r>=ROWS || c>=COLS
        || heights[r][c]<prevHeight){
            return;
        }
        visited.add(coords);
        dfs(r+1,c,heights,heights[r][c],visited);
        dfs(r,c+1,heights,heights[r][c],visited);
        dfs(r,c-1,heights,heights[r][c],visited);
        dfs(r-1,c,heights,heights[r][c],visited);
    }
}
