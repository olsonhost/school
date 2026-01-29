package olson1and2;

import java.util.Scanner;

public class Program2 {

	/*
	 * Erik Olson Program 2 SPC ID# 2576410
	 * 
	 * This program does the following things:
	 * 
	 * Write a program that prompts the user to enter two double values, the first
	 * one the amount due on a bill and the second item the amount of money given to
	 * the clerk. The program must make change with dollar bills, quarters, dimes,
	 * nickels, and pennies. The clerk does not have any 50 cent pieces. For this
	 * program, we can assume the amount of money given is equal to or greater than
	 * the amount due. Sample out shown below. The output needs to be readable but
	 * does not have to match precisely.
	 * 
	 * Sample Output 1
	 * 
	 * Example Output from running code. Enter the total cost of the purchase 23.04
	 * Enter the amount of money give to the clerk 25.00
	 * 
	 * Change returned - Dollars 1 Quarters 3 Dimes 2 Nickles 0 Cents 1
	 * 
	 * Sample Output 2
	 * 
	 * Enter the total cost of the purchase: 4.23 Enter the amount of money given to
	 * the clerk: 6 Change returned: : Dollars: 1 Quarters: 3 Dimes: 0 Nickels: 0
	 * Pennies: 2
	 * 
	 */

	public static void main(String[] args) {
		// Prompt the user to Enter the total cost of the purchase
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the total cost of the purchase");
		double totalCost = scanner.nextDouble();
		System.out.println("Enter the amount of money given to the clerk");
		double amountGiven = scanner.nextDouble();
		double change = amountGiven - totalCost;

		// Convert change to cents to avoid floating-point issues
		int cents = (int) Math.round(change * 100);

		int dollars = cents / 100;
		cents %= 100;

		int quarters = cents / 25;
		cents %= 25;

		int dimes = cents / 10;
		cents %= 10;

		int nickels = cents / 5;
		cents %= 5;

		int pennies = cents;

		System.out.println("Change returned: ");
		System.out.println("Dollars: " + dollars);
		System.out.println("Quarters: " + quarters);
		System.out.println("Dimes: " + dimes);
		System.out.println("Nickels: " + nickels);
		System.out.println("Pennies: " + pennies);
		scanner.close();

	}

}
