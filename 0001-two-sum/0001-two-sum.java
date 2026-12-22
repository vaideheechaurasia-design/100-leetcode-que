class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] temp = new int[2];
        int sum = 0;

        for(int i=0; i<nums.length-1; i++){
            for(int j=i+1; j<nums.length; j++){  //same element can not be used more than one
                sum = nums[i] + nums[j];
                if(sum == target){
                    temp[0] = i;
                    temp[1] = j;
                }
            }
        }
        return temp;
    }
}