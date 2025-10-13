int charArea(char [][] grid, char ch) {
  int nRow = grid.length()
  int nCol = grid[0].length();
  int minRow = nRow;
  int maxRow = -1;
  int minCol = nCol;
  int maxCol = -1;
  for (int i = 0; i < nRow; i++) {
    for (int j = 0; j < nCol; j++) {
      if (grid[i][j] == ch) {
        if (i < minRow) {
          minRow = i;
        }
        if (i > maxRow) {
          maxRow = i;
        }
        if (j < minCol) {
          minCol = j;
        }
        if (j > maxCol) {
          maxCol = j;
        }
      }
    }
  }
  if (maxRow == -1) {
    return 0;
  }
  return (maxRow - minRow + 1) * (maxCol - minCol + 1);
}