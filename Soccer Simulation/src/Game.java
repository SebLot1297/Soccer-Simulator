import java.io.BufferedReader;
import java.io.FileReader;



public class Game {
	
public static String venue; // maybe?
public static int matchStakes; //out of 10

public static Team home;

public static Team away;

public static double slice = 0.25;
public static double fullTime = 60 *90;
public static SoccerBall ball = new SoccerBall();
public static SoccerField field;
//referee-> tbd
//uncertain events/randomness ->tbd

public static Team readRosterInputFile(String file){
    try(BufferedReader reader = new BufferedReader(new FileReader(file))){
        String[] teamData = reader.readLine().trim().split("\\s+");
        Team team = new Team(teamData[0], Integer.parseInt(teamData[1]),Integer.parseInt(teamData[2]));
        

        String line;
        while((line = reader.readLine())!= null){
            String[] playerData = line.trim().split("\\s+");
            int ratings[] = new int[9];
            for(int i = 3; i<playerData.length-1;i++)
                ratings[i-3] = Integer.parseInt(playerData[i]);


            team.teamPlayers.add(new Player(playerData[0], Integer.parseInt(playerData[1]),
                 Integer.parseInt(playerData[2]), ratings, playerData[playerData.length-1]));
            
        }
        if(team.teamPlayers.size()==11)
            return team;
        return null;
    }
    catch(Exception e){
        e.printStackTrace();
        return null;
    }
   
}

public static boolean readTacticInputFile(Team team, String file){
    try(BufferedReader reader = new BufferedReader(new FileReader(file))){
        String[] tacticData = reader.readLine().trim().split("\\s+");
        Tactic tactic = new Tactic(tacticData[0], tacticData[1], tacticData[2]);
        team.setTactic(tactic);
        return true;
    }
    catch(Exception e){
        e.printStackTrace();
        return false;
    }
}

public static void main(String[] args){
    //the setup
    home = readRosterInputFile("homeRoster.txt");
    if(home == null){
        System.out.println("there was an error creating the teams");
        return;
    }

   if( readTacticInputFile(home, "homeTactic.txt") == false){
    System.out.println("there was an error creating the tactic");
        return;
   }
    

    home.setHomefield(true);
   away =  readRosterInputFile("awayRoster.txt");
   if(away == null){
        System.out.println("there was an error creating the teams");
        return;
    }
    if(readTacticInputFile(away, "awayTactic.txt") == false){
        System.out.println("there was an error creating the tactic");
        return;
    }
    away.setHomefield(false);
    int coinFlip = (int)(Math.random() * 2) + 1;
    if(coinFlip == 1) home.inPossesion = true;
    else away.inPossesion = true;
    field = new SoccerField(away, home, ball);


    //testing
    System.out.println(home);
    for(int i = 0; i<home.teamPlayers.size();i++){
        System.out.println(home.teamPlayers.get(i));
    }

    System.out.println();
    System.out.println(away);
    for(int i = 0; i<away.teamPlayers.size();i++){
        System.out.println(away.teamPlayers.get(i));
    }

    //the game

}


}

