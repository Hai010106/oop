public static int countPlus(char[][] grid) {
  int rows = grid.length;
  if (rows == 0) return 0;
  int cols = grid[0].length;
  int count = 0;
  for (int i = 0; i < rows; i++) {
    for (int j = 0; j < cols; j++) {
      int size = armLength(grid, i, j);
      if (size >= 2) {
        count++;
      }
    }
  }
  return count;
}

private static int armLength(char[][] grid, int i, int j) {
  char c = grid[i][j];
  int nRow = grid.length; 
  int nCol = grid[0].length;
  int r = 0;
  int l = 0;
  int u = 0;
  int d = 0;
  for (int k = i - 1; k >= 0; k--) {
    if (grid[k][j] == c) {
      u++;
    }
  }
  for (int k = i + 1; k < nRow; k++) {
    if (grid[k][j] == c) {
      d++;
    }
  }
  for (int k = j - 1; k >= 0; k--) {
    if (grid[i][k] == c) {
      l++;
    }
  }
  for (int k = j + 1; k < nCol; k++) {
    if (grid[i][k] == c) {
      r++;
    } 
  }
  int mini = Math.min(Math.min(u, d), Math.min(l, r));
  return mini;
}