package game;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GameServer {
	
	  public static ArrayList <Player> players = new ArrayList <Player> ();
	  public static ArrayList <Game> games = new ArrayList <Game> ();
	  
	  public void newGame(String playerID){
		   
	   }
	  public static String creatID(){
	   Random random = new Random();
	   int playerID = random.nextInt(900000)+100000;
	   return Integer.toString(playerID);
	   }
	  public static void viewAllGames() {
		  for(Game item : games) {
			  System.out.println("Game ID: " + item.getGameID());
			  System.out.println("Player ID: " + item.getPlayerID());
			  System.out.println("Attempts: " + item.getAttempts() + "\n");
		  }
	  }
	  public static void viewPlayerGames(String playerID) {
		  for(Game g1 : games) {
			  if(g1.getPlayerID().equals(playerID)) {
				  System.out.println("Game ID: " + g1.getGameID());
				  System.out.println("Attempts: " + g1.getAttempts() + "\n");
			  }
		  }
	  }
	  public static String viewBestPlayer() {
		  for(Game g1 : games) {
			  if(g1.getAttempts() == Player.getBestScore()) {
				  return g1.getPlayerID();
			  }
		  }
		return null;
	  }
	  public static void getTheLongestGame() {
		  int longestTrys = 0;
		  int gameID = 0;
		  String playerID = null;
		  for(Game g1 : games) {
			  while(longestTrys < g1.getAttempts()) {
				  longestTrys = g1.getAttempts();
				  gameID = g1.getGameID();
				  playerID = g1.getPlayerID();
			  }
			 }
		  System.out.println("Game ID: " + gameID);
		  System.out.println("Player ID: " + playerID);
		  System.out.println("Longest attempt: " + longestTrys + "\n");
	  }

	public static void main(String[] args) {
		
		  
	
		  int gameAnswer = 0;
		  while (true) {
		  System.out.println("Enter number of operation which you want to do:");
		  System.out.println("1- Start game");
		  System.out.println("2- View all games");
		  System.out.println("3- View player games");
		  System.out.println("4- View best player");
		  System.out.println("5- Get the longest game");
		  System.out.println("6- Close the program");
		  
		  Scanner input1 = new Scanner(System.in);
		  gameAnswer = input1.nextInt();
		  
		  if(gameAnswer == 1) {
			  System.out.println("\nIf you are a new player enter \"1\" else enter \"2\":");
			  Scanner input2 = new Scanner(System.in);
			  int playerAnswer = input2.nextInt();
			  
			  if(playerAnswer == 1) {
				  String playerID =	creatID();
				  System.out.printf("Your player ID is: %s\n\n", playerID);
				  Player p = new Player(playerID);
				  Game g = new Game();
				  g.startGame(playerID);
				  games.add(g);
				  players.add(p);
			  }
			  
			  else {
				  System.out.print("Enter your player ID: ");
				  Scanner input3 = new Scanner(System.in);
				  String pID = input3.nextLine();
				  int k = 0;
				  for(Player p1 : players) {
					  if(p1.getPlayerID().equals(pID)) {
						  k = 1;
						  Player p = new Player(pID);
						  Game g = new Game();
						  g.startGame(pID);
						  games.add(g);
					  }
					  
					 }
				  if(k == 0) {
					  System.out.println("[Error] Your player ID isn't correct.\n");
				  }
				  
			  }
			  
		  }
		  
		  else if(gameAnswer == 2) {
			  viewAllGames();
		  }
		  
		  
		  else if(gameAnswer == 3) {
			  System.out.print("Enter your player ID: ");
			  Scanner input4 = new Scanner(System.in);
			  String pID = input4.nextLine();
			  for(Player p1 : players) {
				  if(p1.getPlayerID().equals(pID)) {
					  viewPlayerGames(pID);
				  }
			  }
		  }
		  
		  
		  else if(gameAnswer == 4) {
			  System.out.print("Best player's ID: ");
			  System.out.println(viewBestPlayer());
			  for(Game g1 : games) {
				  if(g1.getAttempts() == Player.getBestScore()) {
					  System.out.println("Game ID: " + g1.getGameID());
					  System.out.println("Attempts: " + g1.getAttempts() + "\n\n");
					  
				  }
			  }
		  }
		  
		  else if(gameAnswer == 5) {
			  getTheLongestGame();
		  }
		  
		  
		  else if(gameAnswer == 6) {
			  System.out.println("Good Bye!");
			  break;
		  }
		  
		  else {
			  System.out.print("[Error] ");
		  }
		  
	   }
		  
		  
	}

}
