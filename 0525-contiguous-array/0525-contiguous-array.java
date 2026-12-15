class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        int prefixSum = 0;
        int n = nums.length;
        int max = 0;
        map.put(0,-1);
        for(int i=0;i<n;i++){
            if(nums[i]==1) prefixSum+=1;
            else prefixSum-=1;
            if(map.containsKey(prefixSum)){
                max = Math.max(max, i-map.get(prefixSum));
            }
            else{
                map.put(prefixSum,i);
            }
        }
        return max;
    }
}