import java.util.Scanner;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


public class GroceryReceipt{

	public static void main(String[] args){

           Scanner scanner=new Scanner(System.in);

       
           System.out.print("Login, enter your name!:");
           String cashierName=scanner.nextLine();
           
           System.out.print("Enter your registration number:");
           String registrationNumber=scanner.nextLine();

           double organicBananaUnitPrice = 3D;
           System.out.print("How many organic bananas?:");
           int organicBananaQuantity = scanner.nextInt();
           double organicBananaSubtotal = organicBananaUnitPrice * organicBananaQuantity;

           double wholeWheatBreadUnitPrice = 8D;
           System.out.print("How many whole wheat bread?:");
           int wholeWheatBreadQuantity = scanner.nextInt();
           double wholeWheatBreadSubtotal = wholeWheatBreadUnitPrice * wholeWheatBreadQuantity;
  
           double gallonOfMilkUnitPrice = 4D;
           System.out.print("How many gallon of milk?:");
           int gallonOfMilkQuantity = scanner.nextInt();
           double gallonOfMilkSubtotal = gallonOfMilkUnitPrice * gallonOfMilkQuantity;

           double freshGroundCoffee12OzUnitPrice = 10D;
           System.out.print("How many Fresh Ground Coffee 12oz?:");
           int freshGroundCoffee12OzQuantity = scanner.nextInt();
           double freshGroundCoffee12OzSubtotal = freshGroundCoffee12OzUnitPrice * freshGroundCoffee12OzQuantity;

           double loyaltyCardSavings = 4D;
 
           double subtotal = (organicBananaSubtotal + wholeWheatBreadSubtotal + gallonOfMilkSubtotal + freshGroundCoffee12OzSubtotal);
     
           double totalTax = 2D;

           double youSavedToday = 4D;

           double total = (subtotal + totalTax);  
            

// Automatically get and format current date and time
String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));






		System.out.printf("""


    

                   %s          %s
       
        Cashier: %s         Register: %s\n            

        _______________________________________________

        %dx Organic Bananas (PLU 4011)              $%.0f\n  

        %dx Whole Wheat Bread                       $%.0f\n 

        %dx Milk - Gallon                           $%.0f\n 

        %dx Fresh Ground Coffee 12oz                $%.0f\n 

        Loyalty Card savings                       -$%.0f\n

        _______________________________________________

        Subtotal:                                   $%.0f\n  
 
        Tax:                                        $%.0f\n

        You Saved Today:                            $%.2f\n 

        Total:                                      $%.0f\n

        _______________________________________________

        Card:                                ....  4892
 
        Type:                                     Debit
   
        Entry:                                     Chip

        Time:                     

        Ref:                                AUTH-998877

        Status:                                Approved

        """,
        date , time,
        cashierName , registrationNumber,
        organicBananaQuantity , organicBananaSubtotal,
        wholeWheatBreadQuantity ,  wholeWheatBreadSubtotal,
        gallonOfMilkQuantity , gallonOfMilkSubtotal,
        freshGroundCoffee12OzQuantity , freshGroundCoffee12OzSubtotal,
        loyaltyCardSavings,
        subtotal,
        totalTax,
        youSavedToday,
        total
        
 );
	}
}
