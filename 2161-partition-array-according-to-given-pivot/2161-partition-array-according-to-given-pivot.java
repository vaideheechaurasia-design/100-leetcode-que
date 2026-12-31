class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int ans[] = new int[n];
        int index = 0;

        //1. Smaller elements
        for(int i=0; i<n; i++){
            if(nums[i] < pivot){
                ans[index] = nums[i];
                index++;
            }
        }
        //2. Equal elements
        for(int i=0; i<n; i++){
            if(nums[i] == pivot){
                ans[index] = nums[i];
                index++;
            }
        }
        //3. Greater elements
         for(int i=0; i<n; i++){
            if(nums[i] > pivot){
                ans[index] = nums[i];
                index++;
            }
        }
        return ans;
    }
}