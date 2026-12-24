class Solution {
    public int[] numberOfPairs(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int pair = 0;
        int left = 0;

        for(int i : nums){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        for(int val : map.values()){
            pair += val/2;
            left += val%2;
        }
        return new int[]{pair,left};
    }
}