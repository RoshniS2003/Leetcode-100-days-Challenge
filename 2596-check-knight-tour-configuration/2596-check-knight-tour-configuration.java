class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n = grid.length;
        
        // Knight must start at top-left (0, 0) on move 0
        if (grid[0][0] != 0) {
            return false;
        }
        
        int currRow = 0;
        int currCol = 0;
        int totalMoves = n * n - 1;
        
        for (int nextMove = 1; nextMove <= totalMoves; nextMove++) {
            int nextRow = -1;
            int nextCol = -1;
            
            // Find the position of nextMove on the board
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == nextMove) {
                        nextRow = r;
                        nextCol = c;
                        break;
                    }
                }
                if (nextRow != -1) {
                    break;
                }
            }
            
            // Return false if nextMove is missing or not reachable by a knight jump
            if (nextRow == -1 || !isValidKnightMove(currRow, currCol, nextRow, nextCol)) {
                return false;
            }
            
            currRow = nextRow;
            currCol = nextCol;
        }
        
        return true;
    }
    
    private boolean isValidKnightMove(int r1, int c1, int r2, int c2) {
        int dr = Math.abs(r1 - r2);
        int dc = Math.abs(c1 - c2);
        return (dr == 2 && dc == 1) || (dr == 1 && dc == 2);
    }
}