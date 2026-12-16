package src.pieces;

class Rook extends Piece {
     public Rook(String Color) {
          super(Color);
          this.points = 700;
     }
     //! Check this later, it should work, as long as i'm not a monumental dumbass
     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Rook Movement code, shouldn't be too tricky
          if (((startX - endX != 0) && (startY - endY == 0)) || ((startX - endX == 0) && (startY - endY != 0)))
          {return true;}
          return false;
     }

}