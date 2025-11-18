// -------------------------------------------------------
// Assignment_1 {Q2}
// Written by: {name:Haonan LI Student ID:40187232}
// Date: 2023/09/24
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------
/* Algorithm 2:Simple Travel-Time Computer
 * First import Scanner and then determine the ship's constant speed for unit conversion. 
 * Determine the 24 hour day of the Earth's day user input and divide the distance 
 * by the speed to get the hours needed. 
 * Divide the hours by 24 hours to get the number of days needed.
 */
import java.util.Scanner;//we need to import this class

public class A1_Q2 {
	public static void main(String[] args) {
		//Let's declare our scanner
		Scanner keyboard = new Scanner(System.in);
		//Input number speed change to km/h
		final int SPEED = 28000;
		//Enter mile to kilometer conversion rate
		double convert = 1.61;
		//Print out the text
		System.out.println("Project-S Simple Travel-time Computer:");
		System.out.println("++++++++++++++++++++++++++++++++++++++");
		//start a newline
		System.out.println("\n");
		//Print out the text
		System.out.print("Please enter the distance (in km) between the Earth and the extraterrestrial body:");
		//Let's the user input the distance
		double distance = keyboard.nextDouble();
		//print out
		System.out.println(+ distance);
		//print out the text
		System.out.println("Project-S spaceship, constantly travelling at 28000mi/h, will take approximately\n");
		//Find the hours required for the spaceship
		double hour = distance / (SPEED*convert);
		//Input one day is 24 hour
		int dayhour = 24;
		//Calculate the number of days required
		double day = (hour/dayhour);
		//Round the calculated decimal to an integer
		int roundedDay = (int)Math.round(day);
		//Print out the days and the text
		System.out.println(roundedDay + "'Earth-based days' to get to its foreknow extraterrestrial destination.");
		//Start a newline
		System.out.println("\n");
		//Print out the text
		System.out.println("Thank you for your contribution to Project-s");		
		//Close the Scanner
		keyboard.close();
	}
	
}
