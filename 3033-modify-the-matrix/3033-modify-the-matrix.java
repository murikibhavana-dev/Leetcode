class Solution {
    public int[][] modifiedMatrix(int[][] mat) {
        int col = mat[0].length;
        int row = mat.length;
        for(int i=0;i<col;i++){
            int max=0;
            for(int j=0;j<row;j++){
                max = Math.max(max,mat[j][i]);
            }
            for(int j=0;j<row;j++){
                if(mat[j][i]==-1){
                    mat[j][i]=max;
                }
            }
        }
        return mat;
    }
}