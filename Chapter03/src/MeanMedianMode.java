import java.util.Arrays;
import java.util.Scanner;

// Mean O(n), median O(n log n), mode O(n log n).
public class MeanMedianMode {

	public static void main(String[] args) {
		// To read from the keyboard: new Scanner(System.in)
		// Here the sample input is read from a string: size 5, elements 4 8 15 16 23
		Scanner sc = new Scanner("5 4 8 15 16 23");
		double[] arr = readArray(sc);
		sc.close();
		System.out.println();

		double sum = 0;
		for (int i = 0; i < arr.length; i++)
			sum += arr[i];
		double average = sum / arr.length;
		System.out.println("Array: " + Arrays.toString(arr));
		System.out.println("Average: " + average);                // 13.2

		// Varargs: any number of arguments
		System.out.println("average(4, 8, 15)            = " + average(4, 8, 15));   // 9.0
		System.out.println("average(7.5)                 = " + average(7.5));        // 7.5
		System.out.println("average()                    = " + average());           // NaN
		System.out.println("average(new double[] {1, 2}) = " + average(new double[] {1, 2})); // 1.5

		System.out.println("median({6, 2, 8, 4})     = " + median(new double[] {6, 2, 8, 4}));     // 5.0
		System.out.println("median({9, 3, 11, 7, 5}) = " + median(new double[] {9, 3, 11, 7, 5})); // 7.0

		System.out.println("mode({4, 1, 4, 2, 1, 4}) = " + mode(new int[] {4, 1, 4, 2, 1, 4}));     // 4
	}

	// Reads the size first, then the elements; the size is decided at run time
	static double[] readArray(Scanner scanner) {
		System.out.print("Enter the array size: ");
		int size = scanner.nextInt();
		double[] arr = new double[size];
		for (int i = 0; i < size; i++) {
			System.out.print("Enter element " + (i + 1) + ": "); // count from 1 for the user
			arr[i] = scanner.nextDouble();
		}
		return arr;
	}

	// Variable number of arguments: inside the method arr is an ordinary double[]
	static double average(double... arr) {
		if (arr.length == 0)
			return Double.NaN;  // undefined
		var sum = 0.0;
		for (var value : arr)
			sum += value;
		return sum / arr.length;
	}

	// The middle value of the sorted array; a copy is sorted so the caller's array is left intact
	static double median(double[] arr) {
		double[] s = arr.clone();   // copy
		Arrays.sort(s);             // O(n log n)
		int size = s.length;
		double median;
		if (size % 2 == 0) {        // even: the average of the two middle elements
			int m1 = size / 2 - 1, m2 = size / 2;
			median = (s[m1] + s[m2]) / 2;
		} else {                    // odd: the element exactly in the middle
			median = s[size / 2];
		}
		return median;
	}

	// The most frequent value (the array must not be empty); on a tie the smallest value wins
	static int mode(int[] arr) {
		int[] s = arr.clone();
		Arrays.sort(s);             // equal values end up side by side
		int best = s[0], bestCount = 1;
		int count = 1;
		for (int i = 1; i < s.length; i++) {
			if (s[i] == s[i - 1]) count++;
			else count = 1;         // new value
			if (count > bestCount) {
				bestCount = count;
				best = s[i];
			}
		}
		return best;
	}
}

/* Expected output:
Enter the array size: Enter element 1: Enter element 2: Enter element 3: Enter element 4: Enter element 5:
Array: [4.0, 8.0, 15.0, 16.0, 23.0]
Average: 13.2
average(4, 8, 15)            = 9.0
average(7.5)                 = 7.5
average()                    = NaN
average(new double[] {1, 2}) = 1.5
median({6, 2, 8, 4})     = 5.0
median({9, 3, 11, 7, 5}) = 7.0
mode({4, 1, 4, 2, 1, 4}) = 4
*/
