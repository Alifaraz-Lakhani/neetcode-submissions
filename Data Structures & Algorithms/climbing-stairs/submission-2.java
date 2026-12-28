class Solution {
    public int climbStairs(int n) {
        int[] check = new int[2];
        check[1]=1;
        check[0]=1;
        for(int i=2; i<=n; i++){
            int temp=check[1]+check[0];
            check[0]=check[1];
            check[1]=temp;
        }
        return check[1];
    }
}
