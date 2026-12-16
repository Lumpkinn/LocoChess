package src.pieces;

public class King extends Piece {

     
     public King(String Color) {
          super(Color);
     }

     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          if ((Math.abs(startX-endX) == 1) || (Math.abs(startY-endY) == 1) || (((Math.abs(startX - endX) == 1) && (Math.abs(startY - endY) == 1)) ))
          {return true;}
          return false;
     }

     // Unique method for the king, for checks, and checkmate
     protected boolean is_safe() {
          //!Call this method whenever you check if a move is legal. You can't move pinned pieces.
          return true;
     }
}