class Solution {
    private int dfs(int idx, List<Integer> arr, int[] points, int[] dp){
        if(idx>=arr.size()) return 0;
        if(dp[idx]!=-1) return dp[idx];
        // pick 
        int pick = 0;
        if(idx+1 < arr.size() && arr.get(idx+1)==arr.get(idx)+1){
            pick = points[arr.get(idx)] + dfs(idx+2, arr, points, dp);
        }
        else {
            pick = points[arr.get(idx)] + dfs(idx+1, arr, points, dp);
        }
        //skip
        int skip = dfs(idx+1, arr, points, dp);

        return dp[idx] = Math.max(pick, skip);
    }
    public int deleteAndEarn(int[] nums) {
        int[] points = new int[10001];
        for(int x: nums) points[x] += x;
        Arrays.sort(nums);
        List<Integer> arr = new ArrayList<>();
        for(int x: nums){
            if(arr.isEmpty() || arr.get(arr.size()-1)!=x) arr.add(x);
        }
        int[] dp = new int[arr.size()];
        Arrays.fill(dp, -1);
        return dfs(0, arr, points, dp);
    }
}