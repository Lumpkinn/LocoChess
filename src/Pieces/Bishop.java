package src.Pieces;

//* Bishop Code
class Bishop extends Piece {
     
     public Bishop(String Color) {
          super(Color);
     }

     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          //*The most important rule is just making sure that the bishops can only move on their color.
          
          return true;
     }

}
