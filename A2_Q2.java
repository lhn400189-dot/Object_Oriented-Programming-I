// -------------------------------------------------------
// Assignment_2 {Q2}
// Written by: {name:Haonan LI Student ID:40187232}
// Date: 2023/10/05
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------
/*
 * Algorithm 1 : Grade Calculator
 * Use if else to differentiate between the different outputs of score required 
 * for different situations. And use swicth to determine the grade received for specific accomplishments
 */
// import Scanner
import java.util.Scanner;
public class A2_Q2 {
	public static void main(String[] args) {
		//Let's declare our scanner
		Scanner mykey = new Scanner(System.in);
		//print the text that what we need.
		System.out.println("-------****-------****-------****-------****-------****-------");
		System.out.println("Welcome to Grade Calculator");
		System.out.println("-------****-------****-------****-------****-------****-------");
		//To get the space
		System.out.println();
		//print the text
		System.out.print("Enter the student's score (out of 100): ");
		//Let's the user input the score.
		double score = mykey.nextDouble();
		//Use if for the first judgment when score is less than 0
		if (score < 0 ) {
			//print the text.
			System.out.println("The score has to be zero or above. Please try again.");
			//Let's the user input the score.
			score = mykey.nextDouble();
			/* Use if statement to make a second judgment
			 * If the user continues to enter an incorrect value, the program is terminated.
			*/
			if (score < 0 || score > 100 ) {
				//print the text.
				System.out.println("It is still an invalid input. Bye!");
				//terminated the program.
				System.exit(1);
			}
		}
		//use if for the second judgment when score is bigger than 0.
		else if (score > 100) {
				System.out.println("The score has to be below 100. Please try again.");
				//Let's the user input the score.
				score = mykey.nextDouble();
				/* Use if statement to make a second judgment
				 * If the user continues to enter an incorrect value, the program is terminated.
				*/
				if (score < 0 || score > 100 ) {
					//print the text
						System.out.println("It is still an invalid input. Bye!");
						//terminated the program.
						System.exit(1);
					}
			}
		// Int category to calculate the grade level of the achievement. 
		//Use casting to convert decimals to integers.
		int category = (int)score / 10;
		//Using switch to measure specific levels
		switch (category) {
			// if category equal to 10 is A.
			case 10:  
				System.out.println("The student's grade is: A");
				//stop cycle.
				break;
			// if category equal to 9 is still A.
			case 9:
				System.out.println("The student's grade is: A");
				//stop cycle.
				break;
			// if category equal to 8 is B.
			case 8:
				System.out.println("The student's grade is: B");
				//stop cycle.
				break;
			// if category equal to 7 is C.
			case 7:
				System.out.println("The student's grade is: C");
				//stop cycle.
				break;
			// if category equal to 6 is D.
			case 6:
				System.out.println("The student's grade is: D");
				//stop cycle.
				break;
		//The rest of the cases print out F
		default:
			System.out.println("The student's grade is: F");
		}
		//close Scanner.
		mykey.close();
		
	}
}
