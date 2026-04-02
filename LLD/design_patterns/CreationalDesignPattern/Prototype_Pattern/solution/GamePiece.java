package LLD.design_patterns.CreationalDesignPattern.Prototype_Pattern.solution;

public class GamePiece implements Prototype<GamePiece> {

    private int position;
    private String color;

    public GamePiece(int position, String color) {
        this.position = position;
        this.color = color;
    }

    public int getPosition() {
        return position;
    }

    public String getColor() {
        return color;
    }

    @Override
    public GamePiece clone() {
        return new GamePiece(this.position, this.color);
    }

    @Override
    public String toString() {
        return "GamePiece [position=" + position + ", color=" + color + "]";
    }

}
