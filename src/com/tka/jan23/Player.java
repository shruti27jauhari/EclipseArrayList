package com.tka.jan23;

public class Player {
	int jersey_no;
	String p_name;
	int runs;
	int wicket;
	String t_name;
	
	Player(int J_no,String player_nme,int total_run,int total_wickets,String team_name){
		jersey_no=J_no;
		p_name=player_nme;
		runs=total_run;
		wicket=total_wickets;
		t_name=team_name;		
	}

	public int getJersey_no() {
		return jersey_no;
	}

	public void setJersey_no(int jersey_no) {
		this.jersey_no = jersey_no;
	}

	public String getP_name() {
		return p_name;
	}

	public void setP_name(String p_name) {
		this.p_name = p_name;
	}

	public int getRuns() {
		return runs;
	}

	public void setRuns(int runs) {
		this.runs = runs;
	}

	public int getWicket() {
		return wicket;
	}

	public void setWicket(int wicket) {
		this.wicket = wicket;
	}

	public String getT_name() {
		return t_name;
	}

	public void setT_name(String t_name) {
		this.t_name = t_name;
	}

	@Override
	public String toString() {
		return "Player [jersey_no=" + jersey_no + ", p_name=" + p_name + ", runs=" + runs + ", wicket=" + wicket
				+ ", t_name=" + t_name + "]";
	}
	
	
}
