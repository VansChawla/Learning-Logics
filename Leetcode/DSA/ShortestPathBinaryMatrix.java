public class ShortestPathBinaryMatrix {
    // BFS approach to find the shortest path in a binary matrix
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1 || n == 0)
            return -1;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0});
        grid[0][0] = 1;

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}};

        int level = 0;

        while(!q.isEmpty()){
            int N = q.size();
            while(N-- > 0){
                int[] p = q.poll();
                int x = p[0];
                int y = p[1];

                if(x == n-1 && y == n-1){
                    return level+1;
                }

                for(int[] dir : directions){
                    int X = x + dir[0];
                    int Y = y + dir[1];

                    if(X >= 0 && Y >= 0 && X < n && Y < n && grid[X][Y] == 0){
                        q.add(new int[]{X, Y});
                        grid[X][Y] = 1;
                    }
                }
            }
            level++;
        }

        return -1;
    }

    // Another BFS approach to find the shortest path in a binary matrix
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1)
            return -1;

        if (n == 1)
            return 1;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { 0, 0, 1 });
        grid[0][0] = 1;

        int[][] directions = {
                { -1, -1 }, { -1, 0 }, { -1, 1 },
                { 0, -1 }, { 0, 1 },
                { 1, -1 }, { 1, 0 }, { 1, 1 } };

        while (!q.isEmpty()) {
            int[] curr = q.remove();
            int r = curr[0];
            int c = curr[1];
            int dist = curr[2];

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                    if (nr == n - 1 && nc == n - 1) {
                        return dist + 1;
                    }
                    grid[nr][nc] = 1; // Mark as visited
                    q.add(new int[] { nr, nc, dist + 1 });
                }
            }
        }

        return -1;
    }
}
