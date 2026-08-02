package game;

import java.util.ArrayList;
import java.util.Random;

public class Player {

	 private static int numberOfPlayers;
	 private int numberOfPlayedGames;
	 private int bestScore;
	 private String playerID;
	 private ArrayList <Game> gamesHistory = new ArrayList <Game>();
	 
	 
	 public void setPlayerID(String playerID) {
		 for(Game g : GameServer.games) {
			 if(playerID.equals(g.getPlayerID())) {
				 Random random = new Random();
			     int pID = random.nextInt(900000)+100000;
			     playerID = Integer.toString(pID);
			 }
		 }
		 this.playerID = playerID;
	 }
	 public String getPlayerID() {
		 return playerID;
	 }
	 
	 
	 public Player(String playerID){
	  this.playerID = playerID;
	  }
	 public String getID(){
		 return playerID;
	  }
	 public static int getBestScore(){
		 int bestTrys = 1000;
		 for(Game g1 : GameServer.games) {
			 while(g1.getAttempts() < bestTrys ) {
				 bestTrys  = g1.getAttempts();
			 }
		 }
		 return bestTrys;
	  }
	 

	
}
