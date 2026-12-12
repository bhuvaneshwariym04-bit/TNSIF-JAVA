
package org.tnsif.cg.c2tc.oops;
class PUBGPlayer
{
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	PUBGPlayer()
	{
		this.playerID=playerID;
		this. playerName = playerName;
		this.playerType = playerType;
		this.health = health;
	}
	void displayPlayer() {
		System.out.println("PlayerID:"+playerID);
		System.out.println("playerName :"+playerName);
		System.out.println("playerType:"+playerType);
		System.out.println("health:"+health);
		System.out.println("------------------------------");
	}
	
}
public class ConstructorDemo {
	public static void main(String[] args) {
		PUBGPlayer pg1= new PUBGPlayer();
		System.out.println("PUBG Player Details");
		pg1.displayPlayer();
	}
}
