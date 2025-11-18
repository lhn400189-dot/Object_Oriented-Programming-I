// -------------------------------------------------------
// Assignment_2 {Q1}
// Written by: {name:Haonan LI Student ID:40187232}
// Date: 2023/10/04
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------
/*
 * Algorithm 1 : BMI(Body Mass Index) Caculator
 * Use if else to differentiate between the different outputs of BMI values required 
 * for different situations. And add String to use equalTo to distinguish different 
 * output values for different Y, yes.
 */
// import Scanner
import java.util.Scanner;
public class A2_Q1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//Let's declare our scanner
	Scanner mykey = new Scanner(System.in);
	//Print out the text that what we need.
	System.out.println("-------****-------****-------****-------****-------****-------");
	System.out.println("Welcome to BMI Calculator");
	System.out.println("-------****-------****-------****-------****-------****-------");
	//use "\n" to add the space. Do the same with text book.
	System.out.println("\n");
	//Print out the text that what we need.
	System.out.print("Enter weight(in kilograms): ");
	//Let's the user input the weight.
	double weight = mykey.nextDouble();
	//print out the text.
	System.out.print("Enter height(in meters): ");
	//Let's the user input the height.
	double height = mykey.nextDouble();
	//name BMI use double to calculate BMI using double, multiply height by height and divide by weight.
	double BMI = weight/(height*height);
	//Use print of retain the value of BMI to two decimal places.
	System.out.printf("BMI: %.2f\n" , BMI);
	//Print out the text.
	System.out.print("Category: ");
	/*
	 * Use if else to output the different types of BMI values,
	 *  such as "Underweight" for BMI less than 18.5, 
	 * "Normal weight" for BMI less than 24.9, 
	 * "Normal weight" for BMI less than 29.9, 
	 * and "Normal weight" for BMI less than 29.9outputs "Overweight".
	 * In the rest of the cases, use else to output "Obesity".
	 */
	if (BMI < 18.5) {
		System.out.println("Underweight");
	}
	else if (BMI < 24.9) {
		System.out.println("Normal weight");
		}
	else if (BMI < 29.9) {
			System.out.println("Overweight");
			}
		
	else {
		System.out.println("Obesity");
	}
	//Print the text what we need.
	System.out.println("do you some tips according to your BMI?");
	//use string Let's the user input the answer.
	String answer = mykey.next();
	//First use equalsIgnoreCase to case sensitive "yes". Then use || to merge individual "Y" letters.
	if (answer.equals("yes") || answer.equalsIgnoreCase("Y"))  {
		//Continue to use if else to output the sentences needed for different BMI values.
		if (BMI < 18.5) {
			System.out.println("Please eat well and do more excises.");
		}
		else if (BMI < 24.9) {
				System.out.println("Congratulations, you are doing fairly well. Keep on going.");
		}		
		else if (BMI < 29.9) {
					System.out.println("Please watch out what you eat and do more excises!");
				}
	
		else {
			System.out.println("Please contact our experts for professional help.");
		}
	}
	//Output when none of them are YES or Y.
	else {
		System.out.println("Nice to meet you too. Bye!");
	}
	//Close my Scanner.
	mykey.close();
	}
	
}