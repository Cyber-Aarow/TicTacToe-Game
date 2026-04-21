public class Player {
    private String name;
    private int score;
    private char playerLetter;
    
    public Player(int number){
        this.name = "Player " + number;
        this.score = 0;
        if(number == 1) playerLetter = 'X';
        else playerLetter = 'Y';
    }

    public String getName(){
        return name;
    }

    public int getScore(){
        return score;
    }

    public void swapLetter(){
        playerLetter = (playerLetter == 'X') ? 'Y' : 'X';
    }
}
