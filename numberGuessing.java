
import java.util.Random;
import java.util.Scanner;

public class numberGuessing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        System.out.println("Computer choosing the number between 0 - 100");
        int computer = ran.nextInt(101);

        System.out.println("choosing.........");

        System.out.println("pls enter your guessing number between 0 - 100");
        int user = sc.nextInt();
        int cnt = 0;
        while (true) {
            cnt++;
            if (user == computer) {
                System.out.println("yeah! you WIN , your score is " + cnt);
                break;
            } else {
                System.out.println("oh better luck next time");
                if (user < computer) {
                    System.out.println("try BIGGER number");
                }
                if (user > computer) {
                    System.out.println("try LESSER number");
                }
                System.out.println("pls enter your guessing number between 0 - 100");
                user = sc.nextInt();

            }
        }
    }
}