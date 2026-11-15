import java.util.Arrays;

// Inserting into an array (shift right) and removing from it (shift left): O(n).
// The capacity of the array is a.length; the filled part is the first "size" cells.
public class InsertRemove {

	public static void main(String[] args) {
		int[] a = new int[6];                    // capacity 6
		int[] initial = {7, 2, 9, 5, 1};
		for (int i = 0; i < initial.length; i++)
			a[i] = initial[i];
		int size = initial.length;               // 5 cells filled
		System.out.println("Start              : " + Arrays.toString(a) + " size = " + size);

		size = insert(a, size, 1, 4);            // insert 4 at index 1
		System.out.println("insert(index 1, 4) : " + Arrays.toString(a) + " size = " + size);

		size = remove(a, size, 1);               // remove the element at index 1
		System.out.println("remove(index 1)    : " + Arrays.toString(a) + " size = " + size);
	}

	// Precondition: size < a.length and 0 <= index <= size
	static int insert(int[] a, int size, int index, int value) {
		for (int k = size; k > index; k--)
			a[k] = a[k - 1];   // shift right (starting from the right)
		a[index] = value;
		return size + 1;       // new size
	}

	// Precondition: 0 <= index < size
	static int remove(int[] a, int size, int index) {
		for (int k = index; k < size - 1; k++)
			a[k] = a[k + 1];   // shift left (starting from the left)
		a[size - 1] = 0;       // clear the old last cell
		return size - 1;       // new size
	}
}

/* Expected output:
Start              : [7, 2, 9, 5, 1, 0] size = 5
insert(index 1, 4) : [7, 4, 2, 9, 5, 1] size = 6
remove(index 1)    : [7, 2, 9, 5, 1, 0] size = 5
*/
