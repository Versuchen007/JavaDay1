
import javax.swing.JOptionPane;
public class Game{
    public static void main(String[] args){

        int playerId = Integer.parseInt(JOptionPane.showInputDialog("Nhap ID: "));
        String name = JOptionPane.showInputDialog(null,"Nhap ten cua may: ");
        Player pl1 = new Player(playerId, name);

        int sides = Integer.parseInt(JOptionPane.showInputDialog("Nhap so mat xuc xac: "));
        while(sides<2){
            sides = Integer.parseInt(JOptionPane.showInputDialog("Vui long nhap lại: "));
        }
        Die d1 = new Die(sides);
        Die d2 = new Die(sides);

        int b = Integer.parseInt(JOptionPane.showInputDialog("Nhap vao 1 so(1 2 3): "));
        while(b>3){
            b = Integer.parseInt(JOptionPane.showInputDialog("Nhap lai: "));
        }
        switch(b){
            case 1:
                pl1.setBet(1);
                break;
            case 2:
                pl1.setBet(2);
                break;
            case 3:
                pl1.setBet(5);
                break;
        default:
                pl1.setBet(1);
                break;
        }
        int hiep = 0;
        int tiep;
        do{
            hiep ++;
        for(int j =1; j<=3; j++){
            pl1.makeGuess();
            d1.roll();
            d2.roll();
            int tong = d1.getValue() + d2.getValue();
            String o;
            if(tong % 2 == 0){
                o = "Chan";
            }
            else{
                o = "Le";
            }
            String ko = pl1.getGuess();
            if(ko.equals(o)){
                pl1.addPoints(pl1.getBet());
            }
            }
        tiep = Integer.parseInt(JOptionPane.showInputDialog("Choi lai nhan '1', Bo qua nhan '0': "+" "+hiep));
        }while(tiep == 1);
        double tb = (double)pl1.getPoints() / hiep;
        String r = pl1.getRank();
        String ketQua = "ID: " + pl1.getPlayerId() + " - Ten: " + pl1.getFullName() + "\n"
              + "Tong so hiep: " + hiep + "\n"
              + "Tong diem: " + pl1.getPoints() + " (" + r + ")\n"
              + "Diem TB: " + String.format("%.2f", tb) + "\n";
        JOptionPane.showMessageDialog(null, ketQua);
        System.exit(0);
    }
}