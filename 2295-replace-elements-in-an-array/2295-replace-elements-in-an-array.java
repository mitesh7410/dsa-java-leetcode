class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0;i<n;i++){ 
            map.put(nums[i],i);
        }
        n = op.length;
        for(int i=0;i<n;i++){
            int ind =  map.get(op[i][0]);
            nums[ind] = op[i][1];
            map.put(nums[ind],ind);
        }
        return nums;
    }
}