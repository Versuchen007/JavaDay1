import java.util.Scanner;
public class Game{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    String a, b;
    int c, d;

    PlayerƠ player1 = new PlayerƠ();
    PlayerƠ player2 = new PlayerƠ();

    
        System.out.print("Nhap ten 1: ");
        a = sc.nextLine();
        player1.setName(a);
        System.out.print("Nhap so diem ban dau: ");
        c = sc.nextInt();
        player1.addPoint(c);

        sc.nextLine();
        System.out.print("Nhap ten 2: ");
        b = sc.nextLine();
        player2.setName(b);
        System.out.print("Nhap so diem ban dau: ");
        d = sc.nextInt();
        player2.addPoint(d);

        String e = player1.getGuess();
        String f = player2.getGuess();
        System.out.println(player1.getName() +" "+ player1.getPoints() +" "+ e);
        System.out.println(player2.getName() +" "+ player2.getPoints() +" "+ f);

        sc.close();
    }
}