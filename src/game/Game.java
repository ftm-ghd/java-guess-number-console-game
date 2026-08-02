package game;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Game {

	private static int numberOfPlayedGames = 0;
	 private int attempts = 0;
	 private int guessNumber;
	 private int gameID;
	 private String playerID;
	 private ArrayList <Integer> playerGuess = new ArrayList <Integer>();
	 
	 
	 public Game(){
	  numberOfPlayedGames ++;
	  Random random = new Random();
	  gameID = random.nextInt(9000)+1000;
	  for(Game g : GameServer.games) {
			 if(gameID == g.getGameID()) {
				 gameID = random.nextInt(9000)+1000;
			 }
		 }

	  }
	 
	 
	 public int getGameID() {
		 return gameID;
	 }
	 
	 public void setPlayerID(String playerID) {
		 this.playerID = playerID;
	 }
	 public String getPlayerID() {
		 return playerID;
	 }
	 
	 
	 
	 public int startGame(String playerID) {
	  this.playerID = playerID;
	  System.out.println("Welcome!");
	  Random random = new Random();
	  int guessNumber = random.nextInt(10);
	  Scanner input = new Scanner(System.in);
	  
	  System.out.println("In this game, you should guess a number between 0-999 that computer has chosen randomly.\nif you'll want to stop the game anywhere, please enter \"-1\".\n");
	    while (true) {
	      System.out.print("Enter your guess: ");
	      int playerGuesses = input.nextInt();
	      attempts++;
	      if (playerGuesses == -1) {
	    	  return attempts;
	      }
	      else {
	    	  if (playerGuesses == guessNumber) {
	  	        System.out.printf("You Won in %dth step!\n\n\n", attempts);
	  	      return attempts;
	  	      } 
	  	      else if (playerGuesses < guessNumber) {
	  	        System.out.println("Your Guess Is Less Than The Correct Number\n");
	  	      } 
	  	      else {
	  	        System.out.println("Your Guess Is Greater Than The Correct Number\n");
	  	      }
	      }
	    }
	  
	  
	  }

	
	 public void setAttempts(int attempts) {
		 this.attempts = attempts;
	 }
     public int getAttempts() {
    	 return attempts;
     }
     
}
