import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner keyboard = new Scanner (System.in);
        Basket basket = new Basket();
        String input;

        while (true) {
                System.out.print("Enter type (U: Unit, W: Weight, C: Coupon, T: Terminate): ");
                input = keyboard.nextLine().toUpperCase();

                
                if (input.equals("T")) {
                    System.out.println("\nReceipt");
                    basket.print();
                    break;
                }

                try {
                    switch(input){
                        case"U":
                            System.out.print("Enter description: ");
                            String unitItemDescription = keyboard.nextLine();
                        
                            System.out.print("Enter price per unit: ");
                            double unitItemPrice = keyboard.nextDouble();
                            keyboard.nextLine();

                            basket.addItem(new UnitItem(unitItemDescription, unitItemPrice));
                            break;
                    

                        case "W":
                            System.out.print("Enter description: ");
                            String weightItemDescription = keyboard.nextLine();
                        
                            System.out.print("Enter price per kilo: ");
                            double weightItemPrice = keyboard.nextDouble();

                            System.out.print("Enter weight: ");
                            double weightItemWeight = keyboard.nextDouble();
                             keyboard.nextLine();

                            basket.addItem(new WeightItem(weightItemDescription, weightItemPrice, weightItemWeight));
                            break;

                        case "C":
                            System.out.print("Enter coupon: ");
                            String couponDescription = keyboard.nextLine();
                        
                            System.out.print("Enter coupon price: ");
                            double couponPrice = keyboard.nextDouble();
                            keyboard.nextLine();

                            basket.addItem(new Coupon(couponDescription, couponPrice));
                            break;

                    

                        default:
                            System.out.println("Error");
                    }
                    System.out.println("Item added successfully!");
                } catch (InputMismatchException e) {
                    System.out.println("Errorrr");
                    keyboard.nextLine();
                }
            
        }
    }
}
