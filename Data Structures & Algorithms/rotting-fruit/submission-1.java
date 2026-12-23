class Coordinate{
    int x,y;
    Coordinate(int x, int y){
        this.x=x;
        this.y=y;
    }
}

class Solution {
    int [][] dirn = {
        {-1,0},
        {1,0},
        {0,-1},
        {0,1}
    };
    public int orangesRotting(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        Deque <Coordinate> q = new ArrayDeque<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2) q.offerLast(new Coordinate(i, j));
            }
        }
        int curr=0;
        while(true){
            int change=0;
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Coordinate c = q.pollFirst();
                for(var dir : dirn){
                    int a=c.x+dir[0];
                    int b=c.y+dir[1];
                    if(a<0 || a>=m || b<0 || b>=n) continue;
                    if(grid[a][b] == 1){
                        grid[a][b]=2;
                        change=1;
                        q.offerLast(new Coordinate(a , b));
                    }
                }
            }
            
            if(change == 0) break;curr++;            
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) return -1;
            }
        }

        return curr;
    }
}
