package src.pieces;

//* Bishop Code
class Bishop extends Piece {
     
     public Bishop(String Color) {
          super(Color);
          this.points = 300;
     }

     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          //*The most important rule is just making sure that the bishops can only move on their color.
          if((endX-startX) == (endY-startY))
          {return true;}
          return false;
     }

}
//*Pseudocode for bishop*/
//*TL;DR: Move the bishop on the diagonals only, as long as you stick to that, it can't change its color square*/
//* If the value of the ending X position minus starting X position is equal to the ending Y position minus the Starting Y Position, the move is valid */
