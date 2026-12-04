class Solution {
    public void setZeroes(int[][]arr) {
        boolean row[] = new boolean[arr.length];
        boolean col[] = new boolean[arr[0].length];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]==0){
                    col[j] = true; //true
                    row[i] = true; 
                }
            }
        }
         for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(col[j]==true || row[i]==true){
                    arr[i][j] = 0;
                }
            }

         }
         return;
    }
}