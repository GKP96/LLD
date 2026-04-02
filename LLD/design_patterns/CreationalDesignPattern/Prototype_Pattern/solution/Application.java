package LLD.design_patterns.CreationalDesignPattern.Prototype_Pattern.solution;

public class Application {
    


    public static void main(String[] args) {
        

        GameBoard gameBoard = new GameBoard();

        GamePiece gamePiece1 = new GamePiece(1, "W");
        GamePiece gamePiece2 = new GamePiece(3, "B");
        GamePiece gamePiece3 = new GamePiece(2, "B");

        gameBoard.addGamePiece(gamePiece2);
        gameBoard.addGamePiece(gamePiece1);
        gameBoard.addGamePiece(gamePiece3);

        // Now I need to create the Copied Board

        GameBoard copiedGameBoard = gameBoard.clone();

        System.out.println("Original GameBoard: ");
        gameBoard.showGamePieces();

        System.out.println("Copied GameBoard");
        copiedGameBoard.showGamePieces();


    }
}
