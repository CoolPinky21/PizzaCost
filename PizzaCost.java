/* Pizza cost example
   Written by: Joe Dvorak
   Date: August 2020
   
   Ashley Palmer
   June 2025
   Chapter 2
*/
import java.util.*;

public class PizzaCost{
   static Scanner console = new Scanner (System.in);
   
   public static void main(String[] args)
   {
   // declare variables
      double laborCost = .75;
      double rentCost = 1.00;
      double diameter = 16;
      double materials = .05;
      double materialCost = 0;
      double pizzaCost = 0;
   
   // statements
   
      materialCost = materials * diameter * diameter;
      pizzaCost = laborCost + rentCost + materialCost;
   
      System.out.print("The cost of making a 16 inch pizza is: $" +pizzaCost);
   }
}