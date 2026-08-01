//36. Valid Sudoku

import java.util.*;

public class LT36 {
    public static boolean isValidSudoku(char[][] board) {
        int N=9;
        int indx;
        char value;
        HashSet<Character>[] rows = new HashSet[N];
        HashSet<Character>[] cols = new HashSet[N];
        HashSet<Character>[] boxes = new HashSet[N];

        for (int i = 0; i < N; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>(); 
            boxes[i] = new HashSet<>();
        }
        
        for(int i = 0 ; i < N ; i++){
            for (int j=0 ; j<N ; j++){
                value = board[i][j];
                indx= (i/3) * 3 + (j/3);
                if(value == '.'){
                    continue;
                }
                if(rows[i].contains(value) || cols[j].contains(value) || boxes[indx].contains(value)){
                    return false;
                }
                rows[i].add(value);
                cols[j].add(value);
                boxes[indx].add(value);
            }
        }
        return true;
    }


    public static void main(String[] args) {
       char[][] board = 
        {{'8','3','.','.','7','.','.','.','.'}
        ,{'6','.','.','1','9','5','.','.','.'}
        ,{'.','9','8','.','.','.','.','6','.'}
        ,{'8','.','.','.','6','.','.','.','3'}
        ,{'4','.','.','8','.','3','.','.','1'}
        ,{'7','.','.','.','2','.','.','.','6'}
        ,{'.','6','.','.','.','.','2','8','.'}
        ,{'.','.','.','4','1','9','.','.','5'}
        ,{'.','.','.','.','8','.','.','7','9'}};


        System.out.println(board[1][0]);
        System.out.println(isValidSudoku(board));
    }
}
