package src.pieces;

class Queen extends Piece {
     //Constructor for the piece.
     public Queen(String Color) {
          super(Color);
          this.points = 900;
     }
     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Queen movement code, just a mix of bishop, king and rook
          if ((endX - startX) == (endY - startY)) {
               return true;
          }
          if (((startX - endX != 0) && (startY - endY == 0)) || ((startX - endX == 0) && (startY - endY != 0))) {
               return true;
          }

          return false;
     }

}
