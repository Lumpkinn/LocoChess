package src.pieces;

//TODO: Get the best move, and move there
public abstract  class Piece
{
     public String color;
     public boolean hasMoved;

     public Piece(String color)
     {
          this.color = color;
          this.hasMoved = false;
     }

     public int points = 100;

     public abstract boolean isValidMove(int startX, int startY, int endX, int endY);

     public String getColor()
     {
          return color;
     }
     //Should I make a better class for the board?
     
     // Gets the board, and then checks for the possible postions.
     public abstract int[][] bestMove(Space[][] board);
          
}
