package LLD.design_patterns.CreationalDesignPattern.Prototype_Pattern.solution;

import java.util.ArrayList;
import java.util.List;

public class GameBoard implements Prototype<GameBoard> {

    private List<GamePiece> list;

    public GameBoard() {
        list = new ArrayList<>();
    }

    public void addGamePiece(GamePiece gamePiece) {
        list.add(gamePiece);
    }

    public List<GamePiece> getGamePieces() {
        return this.list;
    }

    public void showGamePieces() {
        for (GamePiece gamePiece : list) {
            System.out.println(gamePiece);
        }
    }

    @Override
    public GameBoard clone() {
        GameBoard clonedBoard = new GameBoard();
        for (GamePiece gamePiece : this.list) {
            // clonedBoard.addGamePiece(gamePiece);// shallow copy.
            clonedBoard.addGamePiece(new GamePiece(gamePiece.getPosition(), gamePiece.getColor()));// Deep Copy
            // or here I can also write it as 
            // clonedBoard.addGamePiece(gamePiece.clone());// this is alse a deep copy.
        }
        return clonedBoard;
    }

}
