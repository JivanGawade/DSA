class Solution {
    static int dp[];
    public int rob(int[] arr) {
        int n=arr.length;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        return loot(0,arr);
    }
    public int loot(int i,int[]arr){
        if(i>=arr.length)return 0;
        if(dp[i]!=-1)return dp[i];
        int pick=arr[i]+loot(i+2,arr);
        int skip=loot(i+1,arr);
        int ans = Math.max(pick, skip);
        return dp[i] = ans;
    }
}