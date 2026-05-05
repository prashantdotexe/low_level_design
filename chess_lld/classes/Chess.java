package chess_lld.classes;

import java.util.HashMap;
import java.util.Map;

public class Chess {

}

 
// we also have certain behviours in the move  as common also, like  if uou capture ,
// you do certain things, if you check the king , there is a certain alarm that has to be raised , if you move a piece , there is a certain way to move the piece , so we can have an interface which has all these common behaviours and then all the pieces can implement that interface and then they can have their own implementation of how they move and how they capture and how they check the king and all those things. so we can make it an abstract class or we can make it an interface , if we make it an abstract class then we can have some common implementation of some of the methods and then we can have some abstract methods which will be implemented by the child classes and if we make it an interface then we will have to implement all the methods in the child classes. so it depends on how much common implementation we have and how much different implementation we have in the child classes. if we have a lot of common implementation then we can go for an abstract class and if we have a lot of different implementation then we can go for an interface. this time we are going with abstract class because we have some common implementation of some of the methods and we have some different implementation of some of the methods in the child classes. so we can have an abstract class called Piece and then we can have all the common methods in that class and then we can have the child classes which will extend that abstract class and then they will implement the abstract methods and they will also have their own implementation of the common methods if they want to override them. so this is how we can design our chess game using object oriented programming concepts.

// interface Peice{
//   void move();
//   void getAllPossibleMoves();

// }

abstract class Piece{
  Position currentPosition;
  Board currentBoard;
  private Color color;

   void move( Position destination){
     if(isValid(destination)){
       // move the piece from current position to destination
       currentPosition = destination;
     }

     Piece destinationPiece = currentBoard.get(destination);
     if(destinationPiece != null && destinationPiece.getColor() != this.getColor()){
       // capture the piece at destination
     }

  }
  boolean isValid(Position end){
    Board temp = currentBoard;
    temp.makeMove(this , end);

    if(KingInCheck(temp, color)){
      // check if the move is valid or not
      return false;
    }
    else {
      Piece destinationPiece = currentBoard.get(end);
      if (destinationPiece != null && destinationPiece.getColor() != this.getColor()) {
         return false; // cannot move to a position occupied by a piece of the same color
      }
      return isValidMove();
    }
  }

  // if your king is in check then you cannot make a move which will put your king in check or if your king is in check then you have to make a move which will get your king out of check and if your king is in check and there is no move which can get your king out of check then you are in checkmate and you lose the game. so we can have a method which will check if the king is in check or not and then we can use that method in the isValid method to check if the move is valid or not.


   boolean KingInCheck(Board board, Color color){
     // check if the current king is in check or not
     // we can check if the king is in check by checking if any of the opponent's pieces can move to the king's position or not

     // going to be a bit complex to implement but we can do it by iterating through all the pieces of the opponent and checking if any of them can move to the king's position or not
     return false;
   }

   abstract boolean isValidMove();
  abstract void getAllPossibleMoves();
  public Color getColor(){
    // return the color of the piece
    return color;
  }
}

enum Color{
  WHITE , BLACK;
}

class Board{

  Map<Position , Piece> pieces = new HashMap<>();

  public void makeMove(Piece piece , Position destination){
    // move the piece from from to to
    pieces.remove(piece.currentPosition);
    pieces.put(destination , piece);
  }

  public Piece get(Position position){
    // return the piece at the given position
    return pieces.get(position);
  }

}

class Position{

  int from;
  int to;

}




// Inheritence -> rook is a piece , knight is a piece , bishop is a piece , queen is a piece , king is a piece , pawn is a piece  (is a relationship)

// composition -> a pawn has  a peice , has something which allows it to move , has something which allows it to capture  (has a relationship) .


class Pawn{

  boolean isFirstMove;

  public void enPassant(){
    // implement the en passant move for the pawn

  }
  public void promote(){
    // implement the promotion move for the pawn

  }

}

class King {


  
 // a king can castle with the rook if it is the first move of the king and the rook and there are no pieces between the king and the rook and the king is not in check and the squares that the king will pass through are not under attack by any of the opponent's pieces. so we can implement the castle method for the king by checking all these conditions and if all these conditions are satisfied then we can move the king to the destination position which is two squares away from the current position in the horizontal direction and we can also move the rook to the square next to the king in the opposite direction.
  public void castle(){

  }



  // a king can move one square in any direction and it can also move two squares in the horizontal direction if it is castling with the rook. so we can implement the move method for the king by checking if the destination is one square away from the current position or if it is two squares away in the horizontal direction and if it is castling with the rook or not. if it is a valid move then we can move the king to the destination position.
}

class Queen{
  // a queen can move any number of squares in any direction. so we can implement the move method for the queen by checking if the destination is in the same row or in the same column or in the same diagonal as the current position and if there are no pieces between the current position and the destination position. if it is a valid move then we can move the queen to the destination position.
}

class Rook{
  // a rook can move any number of squares in the horizontal or vertical direction. so we can implement the move method for the rook by checking if the destination is in the same row or in the same column as the current position and if there are no pieces between the current position and the destination position. if it is a valid move then we can move the rook to the destination position.

}

class Bishop{
  // a bishop can move any number of squares in the diagonal direction. so we can implement the move method for the bishop by checking if the destination is in the same diagonal as the current position and if there are no pieces between the current position and the destination position. if it is a valid move then we can move the bishop to the destination position.

}
 
class Knight{
  // a knight can move in an L shape which means it can move two squares in one direction and then one square in the perpendicular direction. so we can implement the move method for the knight by checking if the destination is two squares away in one direction and one square away in the perpendicular direction from the current position. if it is a valid move then we can move the knight to the destination position.

}