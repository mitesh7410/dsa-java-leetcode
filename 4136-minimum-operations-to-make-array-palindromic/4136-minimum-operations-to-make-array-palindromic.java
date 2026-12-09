class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    int find(int x) {
        if(!map.containsKey(x)) {
            map.put(x, x);
        }

        if(map.get(x) != x) {
            map.put(x, find(map.get(x)));
        }

        return map.get(x);
    }
    public int minOperations(int[] nums) {
        int ans = 0, l = 0, r = nums.length-1;

        while(l<r){
            int a = find(nums[l]);
            int b = find(nums[r]);

            if (a!=b){
                map.put(a,b);
                ans++;
            }
            l++;
            r--;
        }
        return ans;
    }
}