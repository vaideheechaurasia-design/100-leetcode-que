class Solution {
    public boolean checkValid(int[][] mat) {
        
        //check rows
        for(int i=0; i<mat.length; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j=0; j<mat.length; j++){
                set.add(mat[i][j]);
            }
            if(set.size()!=mat.length){
                return false;
            }
            
        }
        //check columns
        for(int i=0; i<mat.length; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j=0; j<mat.length; j++){
                set.add(mat[j][i]);

            }
            if(set.size()!= mat.length){
                 return false;
            }
        }
        return true;
        
    }
}