// -------------------------------------------------------
// Assignment_3 {Q2}
// Written by: {name:Haonan LI Student ID:40187232}
// Date: 2023/11/02
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------
/*
 * Algorithm 2 : Skiing Ranker
 * Create two arrays, one to store the name and one to store the time. 
 * Then create three indexes to determine the position of the first two or three names in the array. 
 * Create i to determine the number of loops and the position of the array. 
 * If the input time is less than the time in the array itself, then the second place in the array times 
 * to the third, the first place to the second. Assign i to the first place.
 */


//import Scanner.
import java.util.Scanner;
public class A3_Q2 {

	public static void main(String[] args) {
		//Let's declare our scanner
		Scanner mykey = new Scanner(System.in);
			//print the text.
			System.out.println("Welcome to Mont-Halloween Skiing Contest Ranker.");
			System.out.println("Whenever a skier makes it to the finish line, enter their name and skiing time.");
			//Create an array to hold names of length 20.
			String[] names = new String[20]; 
			//Create an array to hold times of length 20.
			double[] times = new double[20];
			//Create three int's to determine where the first, second and third place finishes are in the array.
			int firstPodiumIndex = 19;
			int secondPodiumIndex = 19;
			int thirdPodiumIndex = 19;
			
		//Use a for loop to determine whether the user continues input or not.
	
			for (int i = 0; i < times.length; i++) {
			//print the text.
			System.out.print("Please input the skier's name: ");
			//User input name
			String name = mykey.nextLine();
			//print the text.
			System.out.print("Please input the skier's time: ");
			//User input time
			double time = mykey.nextDouble();
			mykey.nextLine();
			//Turn the ith position of array names into name. turn the ith position of array times into time.
			names[i] = name;
			times[i] = time;
			/*
			Use if to check that if the newly entered time is less than the value of the first podium index 
			in array times, or if the time of the first place is equal to 0, 
			then assign the position of the second place to the third place, 
			the position of the third place to the second place, and assign i to the first place.
			*/
			if (time < times[firstPodiumIndex] || times[firstPodiumIndex] == 0) {
				thirdPodiumIndex = secondPodiumIndex;
				secondPodiumIndex = firstPodiumIndex;
				firstPodiumIndex = i;
			}
			//Use else if to check if the newly entered time is less than the second place in array times. or is equal to 0, 
			//then assign the second place position to the third place and i to the second place
			else if (time < times[secondPodiumIndex] || times[secondPodiumIndex] == 0) {
				thirdPodiumIndex = secondPodiumIndex;
				secondPodiumIndex = i;
			}
			//Use else if to check if the newly entered time is less than the third place in array times. or is equal to 0,
			//assign i to the third place.
			else if (time < times[thirdPodiumIndex] || times[thirdPodiumIndex] == 0) {
				thirdPodiumIndex = i;
			}
			//print the text. Outputs the value of array names in the first position, and the value of array times in the first position.
			System.out.println("First podium goes to " + names[firstPodiumIndex] + " who made it in " + times[firstPodiumIndex] + " second(s)");
			//Use the if statement to check that if the value at the second position of array times is greater than zero it is proof that it is not the first round of input, 
			//then output the value at the second position of array names and the value at the second position of array times.
			if (times[secondPodiumIndex] > 0 ) {
				System.out.println("Second podium goes to " + names[secondPodiumIndex] + " who made it in " + times[secondPodiumIndex] + " second(s)");
			}
			//Use the if statement to check that if the value at the third position of array times is greater than zero it is proof that it is not the first round of input, 
			//then output the value at the third position of array names and the value at the third position of array times.
			if (times[thirdPodiumIndex] > 0) {
				System.out.println("Third podium goes to " + names[thirdPodiumIndex] + " who made it in " + times[thirdPodiumIndex] + " second(s)");
			}
			// Check if the array can accept more skier
			if (i < names.length - 1) {
				//print the text.
				System.out.print("Do you want to add another skier? y/yes: ");
				// Let the user decide whether to continue Input.
				String choice = mykey.nextLine();	
				//First use equalsIgnoreCase to case sensitive "yes". Then use || to merge individual "Y" letters.
				if (!(choice.equalsIgnoreCase("Yes") || choice.equalsIgnoreCase("Y"))) {
					//break the loop
					break;
				}
			}
			
		}
		//print text.
		System.out.println("Goodbye!");
		//close my Scanner.
		mykey.close();
	}
	
}


