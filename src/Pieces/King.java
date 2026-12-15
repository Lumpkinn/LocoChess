package src.Pieces;

public class King extends Piece {
     public King(String Color) {
          super(Color);
     }

     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Knight movement code, remember that it moves on both axis
          return true;
     }

     // Unique method for the king, for checks, and checkmate
     protected boolean is_safe() {
          //!Call this method whenever you check if a move is legal. You can't move pinned pieces.
          return true;
     }
}