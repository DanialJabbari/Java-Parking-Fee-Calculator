import java.util.Scanner;
public class Tamrin5 {
    // our money
    public static int[] money = {10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

    // logic of our program
    public static boolean changeMoney(int price, int amount) {
            if (price > amount){
                System.out.println("Not enough money");
                return false;
            } else if (price == amount){
                System.out.println("Thank you very much");
                return true;
            } else {
                System.out.println("the change is:");
                // the only logical situation now is: price < amount
                int difference = amount - price;
                for (int i = 0; i < money.length; i++){
                    int count = difference / money[i];
                    if (count > 0) {
                        if (money[i] >= 100) {
                            System.out.println(count + " x " + (money[i] / 100) + "  EUR");
                        } else {
                            System.out.println(count + " x " + money[i] + "  ct");
                        }
                    }
                    difference = difference % money[i];

                }
                System.out.println("Thank you very much");
        }
    return true;
    }

    // main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the price: ");
        double priceInput = input.nextDouble();
        int price = (int) Math.round(priceInput * 100);
        System.out.println("Enter the amount: ");
        double amountInput = input.nextDouble();
        int amount = (int) Math.round(amountInput * 100);
        changeMoney(price, amount);
    }
}