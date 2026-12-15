package src.Pieces;

class Rook extends Piece {
     public Rook(String Color) {
          super(Color);
     }

     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Rook Movement code, shouldn't be too tricky
          return true;
     }

}