// One-dimensional array: declare, fill with a loop, print.
public class ArrayExample {

	public static void main(String[] args) {
		int[] nums = new int[5];                    // 5-element array, elements start at 0
		for (int i = 0; i < nums.length; i++)       // the bound is always i < length
			nums[i] = (i + 1) * 10;                 // 10, 20, 30, 40, 50

		System.out.println("First element: " + nums[0]);
		System.out.println("Third element: " + nums[2]);

		System.out.print("Elements: ");
		for (int x : nums)                          // for-each: when no index is needed
			System.out.print(x + " ");
		System.out.println();

		// Largest element: each element is examined once -> O(n)
		System.out.println("Largest element: " + largest(nums));
	}

	// Returns the largest element of the array (the array must not be empty)
	static int largest(int[] arr) {
		int max = arr[0];
		for (int x : arr)
			if (x > max)
				max = x;
		return max;
	}
}

/* Expected output:
First element: 10
Third element: 30
Elements: 10 20 30 40 50
Largest element: 50
*/
