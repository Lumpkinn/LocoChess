package src.Pieces;

class Queen extends Piece {
     //Constructor for the piece.
     public Queen(String Color) {
          super(Color);
     }

     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Queen movement code, just a mix of bishop and rook
          return true;
     }

}
