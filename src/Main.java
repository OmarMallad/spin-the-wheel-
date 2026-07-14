import java.util.Scanner ;
import java.util.Random ;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in) ;
        Random random = new Random() ;

        String[] wheel = {"🍉" , "🍕" , "🌹"} ;
        int balance = 100 ;
        int bet = 0 ;
        int i = 0 ;
        String result = "" ;

        System.out.println("***************************");
        System.out.println("Welcome to the slot machine");
        System.out.println("***************************");

        System.out.println("You Start with 100$");


        if(balance>0){
            System.out.print("please enter the bet amount : ");
            bet = scanner.nextInt();
            if (bet>0 && bet<balance){
                for (int j = 0; j < 3; j++) {

                    i = random.nextInt(0, wheel.length);
                    result = wheel[i];
                    balance =- bet ;
                    System.out.println(spin(balance, result));

                }


            }
            else {
                System.out.println("Invalid try again please");
            }

        }
        else {
            System.out.println("please enter an amount higher than 0");
        }



    }

    static int spin(int balance , String result ) {



        System.out.println(result);
        return 0 ;
    }

}