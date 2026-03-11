import java.util.Scanner;

/**
 * A console-based Tic-Tac-Toe game supporting two modes:
 * 1. Two players(player 1 = x, Player 2 = 0)
 * 2. Single Player vs unbeatable computer(you = x, computer = 0)
 * 
 * The AI uses the Minimax algorithm, making it impossible to beat.
 * Clean OOP structure, constants, input validation, and reusable methods.
 * 
 * @author acer
 */
public class TicTacToe {
   
    private static final int BOARD_SIZE = 3;
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';
    private static final char EMPTY = ' ';
    
    
    private char[][] board;
    private char currentPlayer;
    private boolean singlePlayer;
    private Scanner scanner;
    
    public TicTacToe() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
        currentPlayer = PLAYER_X;
        singlePlayer = false;
        scanner = new Scanner(System.in);
    }
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++){
            for(int j = 0; j < BOARD_SIZE; j++){
                board[i][j] = EMPTY;
            }
        }
    }
    
    public void play() {
        System.out.println("welcom to Tic-Tac-Toe");
        
        String choice;
        
        do{
            initializeBoard();          // reset board
            currentPlayer = PLAYER_X;  //alwaya start with x.
            singlePlayer = false;      // will be set again.
            
        System.out.print("select game mode (1-two players, 2 -vs computer): ");
        int mode = scanner.nextInt();
        singlePlayer = (mode == 2);
        
        if(singlePlayer) {
            System.out.println("you are Player X (goes first). computer is 0.");
            } else {
               System.out.println("player 1: X  player 2: 0");
            }
        System.out.println("Enter row and column numbers (1-3)\n");
        
        while (true) {
            printBoard();
            
            if (singlePlayer && currentPlayer == PLAYER_O) {
                computerMove();
            } else {
                makeMove();
            }
            if (hasWon()) {
                printBoard();
                System.out.println("player " + currentPlayer + "wins!");
                break;
            }
            if(isBoardFull()){
                printBoard();
                System.out.println("It's a draw!");
                break;
            }
            switchPlayer();
        }
        // Ask to play again
        System.out.print("\nplay again? (y / n): ");
        choice = scanner.next().trim().toLowerCase();
    } while (choice.equals("y") || choice.equals("yes"));
        System.out.println("\nThanks for playing!");
    }
    private void printBoard() {
        System.out.println(" -------------");
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.out.print(" | ");
            for (int j = 0; j < BOARD_SIZE; j++ ){
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n -------------");
        }
        System.out.println();
    }
    private void makeMove() {
        int row, col;
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter row (1-3): ");
            row  = scanner.nextInt() -1;
            System.out.print("Enter column (1-3): ");
            col = scanner.nextInt() -1;
            
            if (isValidMove(row, col)) {
                board[row][col] = currentPlayer;
                break;
            } else {
                System.out.println("Invalid move. cell already taken or out of bounds. Try again.");
            }
        }
    }
    
    private void computerMove() {
        System.out.println("computer (O) is thinking....");
        int[] bestMove =  getBestMove();
        board[bestMove[0]][bestMove[1]] = PLAYER_O;
        System.out.println("Computer placed o at row " + (bestMove[0] + 1)+ ", column " + (bestMove[1] + 1)+ "\n");
    }
    
    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && 
               col >= 0 && col < BOARD_SIZE &&
               board[row][col] == EMPTY;
    }
    
    private boolean checkWin(char player) {
        // check row
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }
        // check columns 
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }  
        }
        // check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
            }
        
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }
    private boolean hasWon() {
        return checkWin(currentPlayer);
    }
    
    private boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++){
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
    private void switchPlayer() {
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O :PLAYER_X;
    }
    /**
     * returns the best move for the computer (O) using the minimax algorithm.
     */
    private int[] getBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[] {-1, -1};
        
        for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[i][j] == EMPTY) {
                board[i][j] = PLAYER_O;
                int score = minimax(false); // next turn is human (minimizing)
                board[i][j] = EMPTY;
                
                if(score > bestScore){
                    bestScore = score;
                    bestMove[0] = i;
                    bestMove[1] = j;
                }
            }
        }
    }
        return bestMove;
}
    
/**
 * Minimax algorith for unbeatable AI.
 * +10 = Computer (0) wins
 * -10 = human (X) wins
 * 0 = Draw
 */
private int minimax(boolean isMaximizing) {
    if (checkWin(PLAYER_O)) return 10;
    if (checkWin(PLAYER_X)) return -10;
    if(isBoardFull()) return 0;
    
    if(isMaximizing) { // Computer's turn (0)
        int bestScore = Integer.MIN_VALUE;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == EMPTY){
                    board[i][j] = PLAYER_O;
                    int score = minimax(false);
                    board[i][j] = EMPTY;
                    bestScore = Math.max(score, bestScore);
                }
        }
    }
        return bestScore;
} else { // Human's turn
        int bestScore = Integer.MAX_VALUE;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for(int j = 0; j < BOARD_SIZE; j++) {
                if(board[i][j] == EMPTY){
                    board[i][j] = PLAYER_X;
                    int score = minimax(true);
                    board[i][j] = EMPTY;
                    bestScore = Math.min(score, bestScore);
                }
            }
        }
        return bestScore;
    }
}
public static void main(String[] args) {
    TicTacToe game = new TicTacToe();
    game.play();
    game.scanner.close();
}
}