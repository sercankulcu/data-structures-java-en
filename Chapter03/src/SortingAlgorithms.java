import java.util.Arrays;

// Basic sorting algorithms: all in place (O(1) extra memory), worst case O(n^2).
public class SortingAlgorithms {

	public static void main(String[] args) {
		int[] arr = {64, 25, 12, 22, 11};
		selectionSort(arr);
		System.out.println("Selection sort : " + Arrays.toString(arr));   // [11, 12, 22, 25, 64]

		int[] a = {5, 2, 4, 1, 3};
		insertionSort(a);
		System.out.println("Insertion sort : " + Arrays.toString(a));     // [1, 2, 3, 4, 5]

		int[] b = {5, 1, 4, 2, 8};
		bubbleSort(b);
		System.out.println("Bubble sort    : " + Arrays.toString(b));     // [1, 2, 4, 5, 8]
	}

	// Each pass brings the smallest element of the unsorted part to the front of that part.
	// n(n-1)/2 comparisons in every case -> O(n^2)
	static void selectionSort(int[] arr) {
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			int minIndex = i;
			for (int j = i + 1; j < n; j++)
				if (arr[j] < arr[minIndex])
					minIndex = j;
			// swap: by index, in place
			int temp = arr[minIndex];
			arr[minIndex] = arr[i];
			arr[i] = temp;
		}
	}

	// The next element is put in its place in the sorted part by shifting.
	// Worst case O(n^2), O(n) on an already sorted array
	static void insertionSort(int[] a) {
		for (int k = 1; k < a.length; k++) {
			int key = a[k];
			int j = k;
			while (j > 0 && a[j - 1] > key) {
				a[j] = a[j - 1];   // shift right
				j--;
			}
			a[j] = key;            // insert
		}
	}

	// Neighboring elements are compared and the larger one moves right.
	// Stops after a pass with no swap: O(n) on an already sorted array, worst case O(n^2)
	static void bubbleSort(int[] a) {
		for (int pass = 0; pass < a.length - 1; pass++) {
			boolean swapped = false;
			for (int j = 0; j < a.length - 1 - pass; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					swapped = true;
				}
			}
			if (!swapped)
				break;             // the array is sorted
		}
	}
}

/* Expected output:
Selection sort : [11, 12, 22, 25, 64]
Insertion sort : [1, 2, 3, 4, 5]
Bubble sort    : [1, 2, 4, 5, 8]
*/
