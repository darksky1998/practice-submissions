class Solution {
    int ROWS = 0; int COLS =0;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        ROWS = image.length;
        COLS = image[0].length;
        int scolor = image[sr][sc];
        dfs(sr,sc,image,scolor,color);
        return image;
    }

    void dfs(int r, int c, int[][] image, int sc, int color){
        if(r<0 || r>=ROWS || c<0 || c>=COLS || image[r][c]!=sc || image[r][c]==color){
            return;
        }
        image[r][c]= color;
        dfs(r+1,c,image,sc,color);
        dfs(r-1,c,image,sc,color);
        dfs(r,c+1,image,sc,color);
        dfs(r,c-1,image,sc,color);
    }

}