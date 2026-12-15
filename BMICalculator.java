import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        // Get weight and height
        System.out.print("Enter your weight in kilograms (kg): ");
        double weight = myScanner.nextDouble();

        System.out.print("Enter your height in meters (m): ");
        double height = myScanner.nextDouble();

        // Perform arithmetic operations
        double bmi = weight / (height * height);

        // Determine health category using if-else
      
        String bmiCategory;

        if (bmi < 18.5) {
            bmiCategory = "Underweight";}
       
       else if (bmi < 25.0) {
                bmiCategory = "Normal weight";}

       else if (bmi < 30.0) {
                bmiCategory = "Overweight";}

       else {
            bmiCategory = "Obese";}


        // Display the results
        System.out.println("BMI: " + bmi);
        System.out.println("Category: " + bmiCategory);
   
 	}
}
