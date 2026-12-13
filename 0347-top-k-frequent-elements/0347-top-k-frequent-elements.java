class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=0;i<n;i++){
            int j = i;
            while(j<n&&nums[i]==nums[j]){
                j++;
            }
            int[] arr = new int[]{nums[i], j-i};
            pq.offer(arr);
            i=j-1;
        }
        int ans[] = new int[k];
        for(int i=0;i<k;i++){
            int[] arr = pq.poll();
            ans[i]=arr[0];
        }
        return ans;
    }
}