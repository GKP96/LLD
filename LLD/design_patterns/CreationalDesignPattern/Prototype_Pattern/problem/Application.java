package LLD.design_patterns.CreationalDesignPattern.Prototype_Pattern.problem;

public class Application {



    public static void main(String[] args) {
        
        GameBoard gameBoard = new GameBoard();

        GamePiece gamePiece1 = new GamePiece(1, "W");
        GamePiece gamePiece2 = new GamePiece(3, "B");
        GamePiece gamePiece3 = new GamePiece(2, "B");
        GamePiece gamePiece4 = new GamePiece(4, "W");
        GamePiece gamePiece5 = new GamePiece(7, "W");
        GamePiece gamePiece6 = new GamePiece(8, "W");

        gameBoard.addGamePiece(gamePiece6);
        gameBoard.addGamePiece(gamePiece2);
        gameBoard.addGamePiece(gamePiece1);
        gameBoard.addGamePiece(gamePiece3);
        gameBoard.addGamePiece(gamePiece4);
        gameBoard.addGamePiece(gamePiece5);

        GameBoard copiedGameBoard = new GameBoard();// THIS PART IS PROBLAMATIC
        for(GamePiece gamePiece: gameBoard.getGamePieces()){
            copiedGameBoard.addGamePiece(gamePiece);
        }

        System.out.println("Original GameBoard: ");
        gameBoard.showGamePieces();

        System.out.println("Copied GameBoard");
        copiedGameBoard.showGamePieces();
    }
}
