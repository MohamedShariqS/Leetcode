class Solution {
    public int orangesRotting(int[][] grid) {
        for(int r=0;r<grid.length;r++){
            for(int c=0;c<grid[0].length;c++){
                if(grid[r][c]== 2){
                    dfs(grid, r,c, 2);
                }
            }
        }
        int min=2;
        for(int[] row:grid){
            for(int cell:row){
                if(cell==1){
                    return -1;
                }
                min= Math.max(min,cell);
            }
        }
        return min-2;
    }
    public void dfs(int[][] grid, int r, int c, int min){
        if(r<0||c<0||r>=grid.length||c>=grid[0].length||grid[r][c]==0||(grid[r][c]>1&& grid[r][c]<min)){
            return;
        }
        grid[r][c]=min;
        dfs(grid,r+1,c,min+1);
        dfs(grid,r-1,c,min+1);
        dfs(grid,r,c+1,min+1);
        dfs(grid,r,c-1,min+1);
    }
}