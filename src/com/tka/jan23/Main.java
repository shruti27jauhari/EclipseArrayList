package com.tka.jan23;

import java.util.ArrayList;

public class Main {
	public static void main(String[] arg) {
		
		ArrayList<Player> al= new ArrayList<Player>();
		al.add(new Player(45, "Rohit Sharma", 418, 0, "MI"));
		al.add( new Player(2, "Suryakumar Yadav", 717, 0, "MI"));
		al.add(new Player(12, "Hardik Pandya", 224, 14, "MI"));
		al.add(new Player(1, "Jasprit Bumrah", 2, 18, "MI"));
		al.add(new Player(10, "Tilak Varma", 343, 0, "MI"));
		al.add(new Player(11, "Trent Boult", 2, 22, "MI"));
		al.add(new Player(15, "Deepak Chahar", 37, 11, "MI"));
		al.add(new Player(3, "Ryan Rickelton", 388, 0, "MI"));
		al.add(new Player(7, "Mitchell Santner", 40, 10, "MI"));
		al.add(new Player(8, "Naman Dhir", 252, 0, "MI"));
		al.add(new Player(19, "Will Jacks", 233, 6, "MI"));
		al.add(new Player(5, "Jonny Bairstow", 85, 0, "MI"));
		
		for(Player p: al) {
			if(p.getRuns()>200) {
				System.out.println(p);
			}
		}
		
		
		}
}
