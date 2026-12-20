class Solution {
    public int deleteGreatestValue(int[][] grid) {
        int m = grid.length,ans=0,n=grid[0].length;
        for(int[] row : grid){
            Arrays.sort(row);
        }
        for(int c=0;c<n;c++){
            int colMax = 0;
            for(int r=0;r<m;r++){
                colMax = Math.max(colMax,grid[r][c]);
            }
            ans += colMax;
        }
        return ans;
    }
}