class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<0) nums[i]=-nums[i];
        }

        Arrays.sort(nums);
        long Max =  0;
        
            Max = Math.max(Max, (long)nums[n-2]*nums[n-1]*100000);
        
        
        return Max;
    }
}