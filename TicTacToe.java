public class TicTacToe {

    private char[][] board; // 3x3 盤面
    private int moves;      // 已下步數（判斷平手用）

    public TicTacToe() {
        board = new char[3][3];
        moves = 0;
    }

    /**
     * 玩家於 (row, col) 放置 'X' 或 'O'
     */
    public void set(int row, int col, char player) {
        if (player != 'X' && player != 'O') {
            throw new IllegalArgumentException("Player must be X or O");
        }
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            throw new IllegalArgumentException("Invalid position");
        }
        if (board[row][col] != '\0') {
            throw new IllegalStateException("Position already occupied");
        }
        board[row][col] = player;
        moves++;
    }

    /**
     * evaluate()：判斷遊戲狀態
     * 回傳：
     * "X"  → X 勝
     * "O"  → O 勝
     * "Draw" → 平手
     * "Pending" → 尚未結束
     */
    public String evaluate() {

        // 檢查列
        for (int r = 0; r < 3; r++) {
            if (board[r][0] != '\0' &&
                board[r][0] == board[r][1] &&
                board[r][1] == board[r][2]) {
                return String.valueOf(board[r][0]);
            }
        }

        // 檢查行
        for (int c = 0; c < 3; c++) {
            if (board[0][c] != '\0' &&
                board[0][c] == board[1][c] &&
                board[1][c] == board[2][c]) {
                return String.valueOf(board[0][c]);
            }
        }

        // 檢查左上到右下的斜線
        if (board[0][0] != '\0' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return String.valueOf(board[0][0]);
        }

        // 檢查右上到左下的斜線
        if (board[0][2] != '\0' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return String.valueOf(board[0][2]);
        }

        // 若盤面已滿 → 平手
        if (moves == 9)
            return "Draw";

        // 未結束
        return "Pending";
    }

    /** 方便 debug */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : board) {
            for (char c : row) {
                sb.append(c == '\0' ? '-' : c);
                sb.append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
