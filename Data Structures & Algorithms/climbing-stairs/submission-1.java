class Solution {
    public int climbStairs(int n) {
        int[] check = new int[n+1];
        check[1]=1;
        check[0]=0;
        for(int i=2; i<=n; i++){
            if(i==2) check[i]=2;
            else check[i]=check[i-1]+check[i-2];
        }
        return check[n];
    }
}
