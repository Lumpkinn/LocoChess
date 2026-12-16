package src.pieces;

class Knight extends Piece {

     
     public Knight(String Color) {
          super(Color);
          this.points = 300;
     }

     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          // Knight movement code, remember that it moves on both axis
          if (((Math.abs((startX - endX)) == 3) && (Math.abs((startY - endY)) == 1)) || ((Math.abs((startY - endY)) == 3) && (Math.abs((startX - endX)) == 1)))
          {return true;}
          return false;
     }

     //cant use an array of object, 
     @Override
     protected int[][] bestMove(Object[][] board)
     {

     }
}
//*Pseudocode for knight movement
//* TL;DR: Move in a L-Shape
//* if starting x position subracted from the ending x position is equal to 3 when put into an absolute value operator,
//* and the y value is equal to one when put in the absoulute value operator
//! OR 
//* StartingY position subtracted from the endingY position is equal to 3 when put into absolute value operator
//* and the x value is equal to 1 when put in absolute value operator*/ 