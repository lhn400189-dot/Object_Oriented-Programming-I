// -------------------------------------------------------
// Assignment_3 {Q1}
// Written by: {name: Haonan LI Student ID:40187232}
// Date: 2023/11/02
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------
/*
 * Algorithm 1 : Basic Calculator: Addition and Subtraction
 * Use a while loop to determine if the user will loop through it. 
 * Use if else if statements to determine whether an operation is additive or subtractive. 
 * Use a for loop to do addition. Create sum as 0. Have the user enter cout the number of number to be operated on.
 * the condition is set to i is less than count. then the number of times to be looped. Each loop adds number to sum.
 * The final output is sum. subtraction is done using a for loop with i set to 1 because the 
 * first number needs to be used to subtract the number that follows.
 */


import java.util.Scanner;
public class A3_Q1 {

	public static void main(String[] args) {
		//Let's declare our scanner
		Scanner mykey = new Scanner(System.in);
		//set a boolean to determine whether it's true or false.
		boolean answer = true;
		//print the text.
			System.out.println("Welcome to this calculator, offering Addition and Subtraction.");
			//Use a while loop to determine whether or not to run the entire calculation program.
		while (answer) {
			//print the text.
			System.out.print("Please select 1 for Addition or 2 for Subtraction: ");
			//Let's the user input 1 or 2 to determine use addition or subtraction.
			int choice = mykey.nextInt();
			//If the input value is 1, then use addition.
			if (choice == 1) {
				//print the text.
				System.out.print("Please input your numbers: ");
				//Set sum value is 0.
				double sum = 0;
				//Let's the user input the value count.
				int count = mykey.nextInt();
				//use for loop set i = 0 and Determine if i is less than count.if i less than count then 1++.
				for (int i =0; i<count ; i ++) {
					//Let's the user input the value number.
					double num = mykey.nextDouble();
					//sum = sum + number.
					sum += num;
				}
				// use printf to two decimal digits.
				System.out.printf("The result of your addition is: %.2f\n" , sum);
	
			}
			//use else if the input value is 2, then use subtraction.
			else if (choice == 2) {
				//print out the text.
				System.out.print("Please input your numbers: ");
				//Let's the user input the value number.
				int count = mykey.nextInt();
				//Let's the user input the result number.
				double result = mykey.nextDouble();
				//e for loop set i = 1 and Determine if i is less than count.if i less than count then 1++.
				for (int i = 1; i < count; i++) {
					//Let's the user input the value number.
					double num = mykey.nextDouble();
					//result = result - number
					result -= num;
				}
				// use printf to two decimal digits.
				System.out.printf("The result of your Subtraction is: %.2f\n" , result);
	
			}
			//print the text.
			System.out.print("Do you want to perform another operation? y/yes: ");
			// let the user input the yes or no to decide want continued or not.
			String option = mykey.next();
			//First use equalsIgnoreCase to case sensitive "yes". Then use || to merge individual "Y" letters.
			if (!(option.equalsIgnoreCase("yes") || option.equalsIgnoreCase("Y") )) {
				//if not equals yes or Y then answer become false.while loop finish.
				answer = false;
			}
				
		}
		//print the text.
		System.out.println("Goodbye!");
		//close the Scanner.
		mykey.close();
	}
	
}