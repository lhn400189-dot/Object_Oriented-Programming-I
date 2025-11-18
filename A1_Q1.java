// -------------------------------------------------------
// Assignment_1 {Q1}
// Written by: {name:Haonan LI Student ID:40187232}
// Date: 2023/09/24
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------

/*
 * Algorithm 1 : Simple Cipher Program
 * Design constants with result_1,2,3,4,5,6 to represent the Z-value 
 * Divide the given two constants and add them to get the Z-value 
 * after finding the remainder.
 */
public class A1_Q1 {
	public static void main(String[] args) {
		//Print out text.
		System.out.println("Projects-S Access System:6-Piece Puzzle Authentication Challenge:");
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		/*Give all the number we use.
		 * The result is obtained by sum the results of the division operation and the remainder.
		 */
		int a = 7;
		int b = 5;
		int result_1 = (a/b)+(a%b);
		int d = 8;
		int e = 3;
		int result_2 = (d/e)+(d%e);
		int f = 4;
		int g = 2;
		int result_3 = (f/g)+(f%g);
		int h = 20;
		int i = 14;
		int result_4 = (h/i)+(h%i);
		int j = 9;
		int k = 3;
		int result_5 = (j/k)+(j%k);
		int l = 45;
		int m = 20;
		int result_6 = (l/m)+(l%m);
		//Print out all the number we used and the result we get. using \t and space to full the format.
		System.out.print(+ a + " @ " + b );
		System.out.print("\t"+ d + " @ " + e);
		System.out.print("\t"+ f + " @ " + g);
		System.out.print("\t"+ h + " @ " + i);
		System.out.print("\t  "+ j + " @ " + k);
		System.out.println("\t  "+ l + " @ " + m);
		System.out.println("  |\t  |\t  |\t   |\t    |\t     |\t  ");
		System.out.print("  "+ result_1 + "\t  " + result_2 + "\t  " + result_3 + "\t  ");
		System.out.println(" " + result_4 + "\t    " + result_5 + "\t     " + result_6 );
		//Print out the text.
		System.out.println("At Project-S, we employ multi-factor authentication because one password is never enough.");
		
	}
	
}
