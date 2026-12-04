import java.util.ArrayList;

public class Team {

private String teamName;
private int fanbaseStrength; // out of 10
private boolean homefield;
private int morale; //out of 10
private Tactic tactic;
 // capped at 11 to not work with substitutions just yet
public ArrayList<Player> teamPlayers = new ArrayList<>();
public boolean inPossesion;
public Team(String name, int fS,  int m){
	
	setTeamName(name);
	setFanbaseStrength(fS);
	setMorale(m);
	
	inPossesion = false;
}
public String getTeamName() {
	return teamName;
}
public void setTeamName(String teamName) {
	this.teamName = teamName;
}
public int getFanbaseStrength() {
	return fanbaseStrength;
}
public void setFanbaseStrength(int fanbaseStrength) {
	this.fanbaseStrength = fanbaseStrength;
}
public boolean isHomefield() {
	return homefield;
}
public void setHomefield(boolean homefield) {
	this.homefield = homefield;
}
public int getMorale() {
	return morale;
}
public void setMorale(int morale) {
	this.morale = morale;
}
public Tactic getTactic() {
	return tactic;
}
public void setTactic(Tactic tactic) {
	this.tactic = tactic;
}
@Override 
public String toString(){
	return teamName + ": "+ fanbaseStrength+", " +morale+ ", "+ getTactic().getFormation()+ " "
		+getTactic().getStyleOfPlay()+ " " + getTactic().getPress();
}


}
