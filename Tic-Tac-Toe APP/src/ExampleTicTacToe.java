// Jonathan Sonnek
// April 21 2026
// Tic-Tac-Toe APP

import java.util.Scanner;

class TTT{
    static Scanner userinput = new Scanner(System.in);
    char[][] board = {{'.','.','.'},{'.','.','.'},{'.','.','.'}};
    int turn = 1;
    char player = 'X';

    public void printBoard (){
        int i,j;
        System.out.println("");
        for (i=0;i<=2;i++)
        {
            for (j=0;j<=2;j++)
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("");
        }
    }
    public void move(int i, int j){
        board[i][j] = player;
        turn++;
    }
    public void unDoMove(int i, int j){
        board[i][j] = '.';
        turn--;
    }
    public void switchPlayers (){
        if (player == 'X') {player = 'O';}
        else player = 'X';
    }

    public boolean isLegal(int i, int j){
        if (board[i][j] == '.') return true;
        else return false;
    }

    public boolean winner(){
        int i;
        boolean test = false;
        for (i = 0; i<=2;i++)
        {
            if ((board[i][0]==board[i][1]) && (board[i][1]==board[i][2]) &&
                    (board[i][0]!='.'))
            {test = true;}
            if ((board[0][i]==board[1][i]) && (board[1][i]==board[2][i]) &&
                    (board[0][i]!='.'))
            {test = true;}
        }
        if ((board[0][0]==board[1][1]) && (board[1][1]==board[2][2]) &&
                (board[0][0]!='.'))
        {test = true;}

        if ((board[2][0]==board[1][1]) && (board[1][1]==board[0][2]) &&
                (board[2][0]!='.'))
        {test = true;}
        return test;
    }

    public void human() {
        int i,j;

        boolean test = false;  //have I found a place to go
        while (test == false)
        {
            System.out.println("\nEnter Coordinates Where To Go Separated By A Space...");
            i = userinput.nextInt();
            j = userinput.nextInt();
            userinput.nextLine();
            if (isLegal(i-1,j-1) == true) {test = true; move(i-1,j-1);}
        }
    }
    public void ai(){
        int i,j;
        //random
        boolean test = false; // have I found a place to go

        // Check for various winning moves
        // Checking Rows for winning moves
        for (i = 0; i <= 2 && !test; i++) {
            if (board[i][0] == 'O' && board[i][1] == 'O' && board[i][2] == '.') { move(i, 2); test = true; }
            if (board[i][0] == 'O' && board[i][2] == 'O' && board[i][1] == '.') { move(i, 1); test = true; }
            if (board[i][1] == 'O' && board[i][2] == 'O' && board[i][0] == '.') { move(i, 0); test = true; }
        }

        // Checking Columns for winning moves
        for (j = 0; j <= 2 && !test; j++) {
            if (board[0][j] == 'O' && board[1][j] == 'O' && board[2][j] == '.') { move(2, j); test = true; }
            if (board[0][j] == 'O' && board[2][j] == 'O' && board[1][j] == '.') { move(1, j); test = true; }
            if (board[1][j] == 'O' && board[2][j] == 'O' && board[0][j] == '.') { move(0, j); test = true; }
        }

        // Checking Diagonals for winning moves
        if (!test && board[0][0]=='O' && board[1][1]=='O' && board[2][2]=='.') { move(2, 2); test = true; }
        if (!test && board[0][0]=='O' && board[2][2]=='O' && board[1][1]=='.') { move(1, 1); test = true; }
        if (!test && board[1][1]=='O' && board[2][2]=='O' && board[0][0]=='.') { move(0, 0); test = true; }
        if (!test && board[2][0]=='O' && board[1][1]=='O' && board[0][2]=='.') { move(0, 2); test = true; }
        if (!test && board[2][0]=='O' && board[0][2]=='O' && board[1][1]=='.') { move(1, 1); test = true; }
        if (!test && board[1][1]=='O' && board[0][2]=='O' && board[2][0]=='.') { move(2, 0); test = true; }

        // Check various oponent winning moves to block
        // Checking Rows for blocking moves
        for (i = 0; i <= 2 && !test; i++) {
            if (board[i][0] == 'X' && board[i][1] == 'X' && board[i][2] == '.') { move(i, 2); test = true; }
            if (board[i][0] == 'X' && board[i][2] == 'X' && board[i][1] == '.') { move(i, 1); test = true; }
            if (board[i][1] == 'X' && board[i][2] == 'X' && board[i][0] == '.') { move(i, 0); test = true; }
        }

        // Checking Columns for blocking moves
        for (j = 0; j <= 2 && !test; j++) {
            if (board[0][j] == 'X' && board[1][j] == 'X' && board[2][j] == '.') { move(2, j); test = true; }
            if (board[0][j] == 'X' && board[2][j] == 'X' && board[1][j] == '.') { move(1, j); test = true; }
            if (board[1][j] == 'X' && board[2][j] == 'X' && board[0][j] == '.') { move(0, j); test = true; }
        }

        // Checking Diagonals for blocking moves
        if (!test && board[0][0]=='X' && board[1][1]=='X' && board[2][2]=='.') { move(2, 2); test = true; }
        if (!test && board[0][0]=='X' && board[2][2]=='X' && board[1][1]=='.') { move(1, 1); test = true; }
        if (!test && board[1][1]=='X' && board[2][2]=='X' && board[0][0]=='.') { move(0, 0); test = true; }
        if (!test && board[2][0]=='X' && board[1][1]=='X' && board[0][2]=='.') { move(0, 2); test = true; }
        if (!test && board[2][0]=='X' && board[0][2]=='X' && board[1][1]=='.') { move(1, 1); test = true; }
        if (!test && board[1][1]=='X' && board[0][2]=='X' && board[2][0]=='.') { move(2, 0); test = true; }

        // Take center if open
        if (!test && isLegal(1, 1)) { move(1, 1); test = true; }

        // Take Corner if open
        if (!test && isLegal(0, 0)) { move(0, 0); test = true; }
        if (!test && isLegal(0, 2)) { move(0, 2); test = true; }
        if (!test && isLegal(2, 0)) { move(2, 0); test = true; }
        if (!test && isLegal(2, 2)) { move(2, 2); test = true; }

        // Else move randomly
        while (test == false) {
            i = (int) (Math.random()*3.0);
            j = (int) (Math.random()*3.0);
            if (isLegal(i,j) == true) {test = true; move(i,j);}
        }
        System.out.println("AI is moving ... ");

    }
}
public class ExampleTicTacToe {
    static Scanner userinput = new Scanner(System.in);
    public static void main (String[] args)
    {
        TTT game = new TTT();
        game.printBoard();
        for (int i = 1;i<=5; i++)
        {
            game.human();
            game.printBoard();
            if ((game.winner() == true) || (i == 5)) {break;}
            game.switchPlayers();
            game.ai();
            game.printBoard();
            if ((game.winner() == true) || (i == 5)) {break;}
            game.switchPlayers();
        }

        if (game.winner() == true) {System.out.println("\nThe winner is " + game.player);}
        else {System.out.println("\nCat Game.");}
    } //end main line
} //end class