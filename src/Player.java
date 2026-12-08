import java.util.Random;
public class Player{
    private int playerId;
    private String fullname;
    private String guess ="";
    private int points = 0;
    private int bet = 1;
        public Player(int id, String Name){
            fullname = Name;
            playerId = id;
        }
        public void setBet(int newBet){
            bet = newBet;
        }
        public void makeGuess(){
            Random rd = new Random();
            int a = rd.nextInt(2);
            if(a==0){
                guess = "Chan";
            }
            else if(a==1){
                guess = "Le";
            }
        }
        public void addPoints(int newPoints){
            points += newPoints;
        }
        public String getRank(){
            String rank;
            if(points>=20){
                rank = "Xuat xac";
            }
            else if(points>=10 && points<20){
                rank = "Gioi";
            }
            else if(points>=5&&points<10){
                rank = "Kha";
            }
            else{
                rank = "Can co gang";
            }
            return rank;
        }
        public int getPlayerId(){
            return playerId;
        }
        public String getFullName(){
            return fullname;
        }
        public String getGuess(){
            return guess;
        }
        public int getPoints(){
            return points;
        }
        public int getBet(){
            return bet;
        }
}