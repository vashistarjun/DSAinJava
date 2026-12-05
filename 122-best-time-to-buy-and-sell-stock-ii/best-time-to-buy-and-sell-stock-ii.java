class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][]= new int[n][2];
        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return f(0,0,prices,dp);
    }
    public int f(int index,int buy,int prices[],int dp[][]){
        if(index==prices.length){
            return 0;
        }
        if(dp[index][buy]!=-1){
            return dp[index][buy];
        }
        if(buy==0){
            return dp[index][buy]=Math.max((-prices[index]+f(index+1,1,prices,dp)),f(index+1,0,prices,dp));
        }
        else{
            return dp[index][buy]=Math.max((prices[index]+f(index+1,0,prices,dp)),f(index+1,1,prices,dp));
        }
    }
}