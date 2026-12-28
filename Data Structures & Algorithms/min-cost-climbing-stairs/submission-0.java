class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] check = new int[2];
        check[0]=cost[0];
        check[1]=cost[1];
        for(int i=2; i<cost.length; i++){
            int temp=cost[i]+Math.min(check[1],check[0]);
            check[0]=check[1];
            check[1]=temp;
        }
        return Math.min(check[1], check[0]);
    }
}
