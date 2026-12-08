class Solution {
    public boolean isValidSudoku(char[][] board) {

        return areRowsValid(board) && areColumnsValid(board) && areBoxesValid(board);
        
    }

    public boolean areRowsValid(char[][] board) {

        for(int i = 0; i < board.length; i ++){
            Set<Character> seen = new HashSet<>();

            for(int j = 0; j < board.length; j++){
                char c = board[i][j];
                if(c == '.'){
                    continue;
                }
                if(!seen.add(c)){
                    return false;
                }
            }

        }
        return true;
    
    }

    public boolean areColumnsValid(char[][] board) {
        for(int i = 0; i < board.length; i ++){
            Set<Character> seen = new HashSet<>();
            for(int j = 0; j < board.length; j ++){
                char c = board[j][i];
                if(c == '.'){
                    continue;
                }

                if(!seen.add(c)){
                    return false;
                }

            }

        }

        return true;
    }

    public boolean areBoxesValid(char[][] board) {
    for (int startRow = 0; startRow < 9; startRow += 3) {
        for (int startCol = 0; startCol < 9; startCol += 3) {
            Set<Character> seen = new HashSet<>();
            for(int i = startRow; i < startRow + 3 ; i++){
                for(int j = startCol; j < startCol + 3; j++){
                    char c = board[i][j];
                    if(c == '.'){
                        continue;
                    }
                    if(!seen.add(c)){
                        return false;
                    }
                }
            }

        }
    }
    return true;
    
    }

}
