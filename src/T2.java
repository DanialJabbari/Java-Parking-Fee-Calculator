import java.util.Scanner;
public class T2 {
    // money to cents:
    public static int[] centBreackdown = {20000, 10000, 5000,2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
    // calculate:
    public static boolean Cal(int hour, int pay){
        int fee = 0;
        if (hour < 2){
            fee = 3 * 100;
            System.out.println("You parked " + hour + " hours, the fee is: " + (fee/100) + "  EUR");
        } else if (hour < 3 ){
            fee = 5 * 100;
            System.out.println("You parked " + hour + " hours, the fee is: " + (fee/100) + "  EUR");

        } else if (hour < 4){
            fee = 7 * 100;
            System.out.println("You parked " + hour + " hours, the fee is: " + (fee/100) + "  EUR");

        }  else if (hour < 5){
            fee = 9 * 100;
            System.out.println("You parked " + hour + " hours, the fee is: " + (fee/100) + "  EUR");

        }  else{
            fee = 900 + ((hour * 100) - 400);
            System.out.println("You parked " + hour + " hours, the fee is: " + (fee/100) + "  EUR");

        }

        if (pay < fee){
            System.out.println("not enough money");
            return false;
        } else if (pay == fee){
            System.out.println("Thank you very much");
            return true;
        } else { int dif = pay - fee;
            System.out.println("Change:");
            for (int i = 0; i < centBreackdown.length; i++) {
                int count =  dif /  centBreackdown[i];
                if (count > 0){
                    if (centBreackdown[i] >= 100){
                    System.out.println(count + " x " + (centBreackdown[i] / 100) + "  EUR");
                } else {
                    System.out.println(count + " x " +  centBreackdown[i] + "  ct");
                    }
                }
                    dif = dif % centBreackdown[i];
            }
            System.out.println("Thank you very much");
            }
    return true;
    }
    // main
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of hours you parked here");
        int hour = input.nextInt();
        System.out.println("Enter the payment");
        int pay = input.nextInt();
        pay = pay * 100;
        Cal(hour, pay);
    }
}
