package src.Pieces;
public abstract  class Piece
{
     public String color;
     public boolean hasMoved;

     public Piece(String color)
     {
          this.color = color;
          this.hasMoved = false;
     }

     public abstract boolean isValidMove(int startX, int startY, int endX, int endY);

     public String getColor()
     {
          return color;
     }
}
