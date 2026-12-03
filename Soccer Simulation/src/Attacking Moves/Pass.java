import java.util.ArrayList;

public class Pass extends Move{
	
	private Player playerWithBall;
	private SoccerBall ball;
	public ArrayList<Move> passingOptions;
	
	public Pass(int executionTime) {
		super(true, "attacking", executionTime, true);
		
	}

	public void createPassingOptions(Team team){
		int vision = playerWithBall.ratings[7];
	}
	
	public ArrayList<Move> getPassingOptions() {
		
		return passingOptions;
		
	}
	
	public void executePass() {
		
	}
	
	

}
