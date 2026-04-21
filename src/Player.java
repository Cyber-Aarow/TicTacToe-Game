public class Player {
    private String name;
    private int score;
    
    public Player(int number){
        this.name = "Player " + number;
        this.score = 0;
    }

    public String getName(){
        return name;
    }

    public int getScore(){
        return score;
    }
}
