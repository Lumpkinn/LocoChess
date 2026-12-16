package src.pieces;

//*Pawn code

//TODO: En Passant, Capturing, Promotion.

public class Pawn extends Piece {
     // This Boolean refers to the direction that the pawn moves in. White pieces
     // move up, and are represented with true, while black pieces are represented by
     // false.
     protected boolean moveDirection;

     //How much the pawn can move, and in what direction. Negative values indicate that its moving down the board, while positive values are moving up it.
     protected int AmountMoved;

     //*Constructor
     public Pawn(String Color) {
          super(Color);
          if (Color == "White")
          {moveDirection = true;}
          else
          {moveDirection = false;}
     }

     //*Move Check, from abstract class Piece
     @Override
     public boolean isValidMove(int startX, int startY, int endX, int endY) {
          //Handling movement!
          if (moveDirection)
          {AmountMoved = 1;}
          else
          {AmountMoved = -1;}

          //Double Move rule
          if (this.hasMoved == false)
          {AmountMoved = 2;}
          else
          {AmountMoved = 1;}
          //! Don't Forget to handle En Passant later!

          //!There's no capturing implemented yet!!! take care of that, and make a special check condition for it as well!
          // Add in the pawn movement, realistically, it'll just take the color, set it to
          // the correct side of the board, and then have it move one in the correct
          // direction
          
          //!Check for Promotion Square!!! 
          
          //?Make sure to account for the black pieces as well. I'm pretty sure that this works, but i'm not 100% sure... 
          if (((startY - endY) == AmountMoved) & endY < 8)
          {
               return true;
          }
          return false;
     }
}
