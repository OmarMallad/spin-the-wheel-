import java.util.Scanner ;
import java.util.Random ;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in) ;
        Random random = new Random() ;

        String[] wheel = {"🍉" , "🍕" , "🌹"} ;
        double balance = 100 ;
        double bet = 0 ;
        int i = 0 ;
        String result = "" ;
        String[] results = new String[3] ;


        System.out.println("***************************");
        System.out.println("Welcome to the slot machine");
        System.out.println("***************************");

        System.out.println("You Start with 100$");

        while(true) {
            if (balance > 0) {
                System.out.print("please enter the bet amount : ");
                bet = scanner.nextInt();
                if (bet > 0 && bet <= balance) {
                    balance -= bet;

                    for (int j = 0; j < 3; j++) {
                        i = random.nextInt(0, wheel.length);
                        result = wheel[i];

                        results[j] = result;

                    }
                    System.out.println("********");
                    System.out.println("Spinning");
                    System.out.println("********");
                    Thread.sleep(2000);
                    balance = spin(balance, bet, results);
                    System.out.println("your balance = " + balance + "$");


                } else {
                    System.out.println("Invalid try again please");
                }

            } else {
                System.out.println("please enter an amount higher than 0");
            }

            if (balance == 0){
                System.out.println("you have 0$");
                break ;
            }


        }
        scanner.close();

    }

    static double spin(double balance , double bet , String[] results ) {
        for (int i = 0; i < results.length; i++) {
            System.out.print(results[i] + "|");
        }
        if(results[0].equals(results[1]) && results[1].equals(results[2])){
            System.out.println("You won , big time");return
             balance += bet*2 ;
        } else if (results[0].equals(results[1]) || results[0].equals(results[2]) || results[1].equals(results[2])) {
            System.out.println("You won");
            return balance += bet*1.5 ;

        }
        else{
            System.out.println("You lost");
        }

        System.out.print("Your balance = ");
        return balance ;
    }

}