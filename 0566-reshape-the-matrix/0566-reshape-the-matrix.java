class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
       int k = 0;
       int m = 0;

       if(mat.length*mat[0].length != r*c){
        return mat;
       }

       int ans[][] = new int[r][c];

       for(int i=0; i<mat.length; i++){
        for(int j=0; j<mat[i].length; j++){
            if(m==c){
                k++;
                m = 0;  //reset m
            }
            ans[k][m] = mat[i][j];
            m++;
        }
       }
       return ans;
    }
}