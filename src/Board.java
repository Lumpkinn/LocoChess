package src;
import src.pieces.*;
public  class Board
{
     enum specialStates {EnPassant, Castling, Pin, NULL }

     //This variable marks whos moving. True for white, false for black
     protected boolean toMove = true;
     
     protected Space[][] ChessBoard;
     public Board()
     {
          this.ChessBoard = new Space[7][7];
          BoardInit();
     }
     private void BoardInit()
     {
          //Finish writing the code for the pieces, and then work on dectection 
          specialStates state = specialStates.NULL; 
          //Checking for special moves
          switch (state)
          {
               case Castling -> {
                    //Handle castling here
                    //!Pseudocode
                    //*If king.hasMoved == true;
                    //*King.postion = new.postion
                    //*rook.position = King.postion
                    //*King.postion = rook.position
               }:
               case Pin -> {
                 //Pin code here


                    }:
               case EnPassant -> {
                 //code here

               }:
               case NULL -> {
                    break;
               }:
          }

          //*Board setup on array!
          String PieceColor = "White";
          //array of pieces to add to board
          Piece[] backrowPieces = [new Rook(PieceColor), new Knight(PieceColor), new Bishop(PieceColor), new Queen(PieceColor), new King(PieceColor), new Bishop(PieceColor), new Knight(PieceColor), new Rook(PieceColor)];

          //White Backrow
          for (int i = 0; i < 8; i++){
               this.ChessBoard[0][i] = backrowPieces[i];
          }
          
          //Black Backrow
          PieceColor = "Black";
          backrowPieces[3] = backrowPieces[4];
          for (int i = 0; i < 8; i++){
               this.ChessBoard[7][i] = backrowPieces[i];
          }

          //Pawns
          for (int i = 0; i!=8; i++){
               this.ChessBoard[1][i]= new Pawn("White");
               //Make sure that these pawns are black!!! (just make a method, and call it using the indices)
               this.ChessBoard[6][i] = new Pawn("Black");
          }          
     }
}
