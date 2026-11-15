import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * Next greater element: for each item, the first item to its right that is greater; -1 if none.
 * The array is scanned right to left; the stack keeps the candidate values in decreasing
 * order from bottom to top (monotonic stack). Each item is pushed and popped at most once -> O(n).
 */
public class NextGreaterElement {

    static int[] nextGreater(int[] arr) {
        int[] result = new int[arr.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                   stack.peek() <= arr[i])
                stack.pop();             // smaller or equal candidates can no longer be the answer
            result[i] = stack.isEmpty()
                     ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 7, 3, 4, 8, 1};
        System.out.println("arr   : " + Arrays.toString(arr));
        System.out.println("result: " + Arrays.toString(nextGreater(arr)));

        int[] arr2 = {2, 5, 3, 1, 4};
        System.out.println("arr   : " + Arrays.toString(arr2));
        System.out.println("result: " + Arrays.toString(nextGreater(arr2)));
    }
}

/* Expected output:
arr   : [4, 7, 3, 4, 8, 1]
result: [7, 8, 4, 8, -1, -1]
arr   : [2, 5, 3, 1, 4]
result: [5, -1, 4, 4, -1]
*/
