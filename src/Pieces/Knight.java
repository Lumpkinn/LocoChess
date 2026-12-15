package src.Pieces;

class Knight extends Piece {
     public Knight(String Color) {
          super(Color);
     }

     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Knight movement code, remember that it moves on both axis
          return true;
     }
}
