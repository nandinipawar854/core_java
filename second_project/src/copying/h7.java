package copying;

public class h7 {

	public static void main(String[] args) {
		//copy constructor means deep copy
		
	


Team t=new Team("csk");
		
		Player player=new Player("mahendra","7",t);
		
		Player p2=new Player(player);
		
		System.out.println(player.name);
		System.out.println(p2.name);
		
		p2.name="virat";
		System.out.println(p2.name);
	}

}
class Player{
	String name;
	String number;
	Team team;
	
	public Player(String name, String number ,Team team) {
		this.name = name;
		this.number = number;
		this.team=team;
	}
	
	public Player(Player player) {
		this.name=player.name;
		this.number=player.number;
		this.team=new Team(player.team);
			
	}	
}
class Team{
	String teamname;

	public Team(String teamname) {
		this.teamname = teamname;
	}
	
	public Team(Team team) {
		
		 
	}
	
	
}

