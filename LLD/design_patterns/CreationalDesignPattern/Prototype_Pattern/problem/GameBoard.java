package LLD.design_patterns.CreationalDesignPattern.Prototype_Pattern.problem;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    private List<GamePiece> list;

    public GameBoard(){
        list = new ArrayList<>();
    }

    public void addGamePiece(GamePiece gamePiece){
        list.add(gamePiece);
    }

    public List<GamePiece> getGamePieces(){
        return this.list;
    }

    public void showGamePieces(){
        for(GamePiece gamePiece: list){
            System.out.println(gamePiece);
        }
    }


}
