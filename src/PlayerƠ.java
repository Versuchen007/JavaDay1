import java.util.Random;
public class PlayerƠ{
    private String name;
    private String guess;
    private int points = 0;
        public void setName(String playerName){
            name = playerName;
            Guess();
        }
        public void Guess(){
            Random rd = new Random();
            int so = rd.nextInt(2);
                if(so == 0){
                    guess = "Cho (chan)";
                }
                else if(so == 1){
                    guess = "Han (le)";
                }
        }
        public void addPoint(int newPoints){
            int np = newPoints;
            points += np;
        }
        public String getName(){
            return name;
        }
        public String getGuess(){
            return guess;
        }
        public int getPoints(){
            return points;
        }
}