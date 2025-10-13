public class TetrisGrid {
    private boolean[][] grid;
    private int nCol;   
    private int nRow;   

    public TetrisGrid(boolean[][] grid) {
        this.nCol = grid.length;
        this.nRow = grid[0].length;

        this.grid = new boolean[nCol][nRow];
        for (int i = 0; i < nCol; i++) {
            for (int j = 0; j < nRow; j++) {
                this.grid[i][j] = grid[i][j];
            }
        }
    }

    public void clearRows() {
        int newJ = 0;
        boolean[][] newGrid = new boolean[nCol][nRow];

        for (int j = 0; j < nRow; j++) {
            boolean fullRow = true;
            for (int i = 0; i < nCol; i++) {
                if (!grid[i][j]) {
                    fullRow = false;
                    break;
                }
            }

            if (!fullRow) {
                for (int i = 0; i < nCol; i++) {
                    newGrid[i][newJ] = grid[i][j];
                }
                newJ++;
            }
        }

        this.grid = newGrid;
    }

    public boolean[][] getGrid() {
        boolean[][] copy = new boolean[nCol][nRow];
        for (int i = 0; i < nCol; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, nRow);
        }
        return copy;
    }
}
