import java.util.Scanner;

public class compoundinterest {
   public static void main(String[] args) {
      Scanner myObj = new Scanner(System.in);

      System.out.println("Enter the principal value:");
      double principal = myObj.nextDouble();

      System.out.println("Enter the annual rate of interest :");
      double rate = myObj.nextDouble();

      System.out.println("Enter the time in years:");
      double time = myObj.nextDouble();

      double totalAmount = principal * Math.pow((1 + rate / 100), time);
      
      double compoundInterest = totalAmount - principal;

      System.out.println("Compound Interest: " + compoundInterest);
      System.out.println("Total Amount: " + totalAmount);

      myObj.close();
   }
}
