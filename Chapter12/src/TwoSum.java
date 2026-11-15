import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// Finding two indices whose values add up to a target: brute force O(n^2) versus an O(n) solution with a map.
public class TwoSum {

    // Tries every pair: O(n^2)
    static int[] twoSumBruteForce(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    // Single pass: values seen so far are kept in a map with their indices, O(n) time and O(n) extra memory
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            int need = target - a[i];     // the partner we need
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(a[i], i);            // value -> index
        }
        return null;                      // no such pair
    }

    public static void main(String[] args) {
        int[] a = {8, 3, 11, 5, 7};
        System.out.println("twoSum(a, 12)       = " + Arrays.toString(twoSum(a, 12)));
        System.out.println("brute force(a, 12)  = " + Arrays.toString(twoSumBruteForce(a, 12)));
        System.out.println("twoSum(a, 100)      = " + Arrays.toString(twoSum(a, 100)));
    }
}

/* Expected output:
twoSum(a, 12)       = [3, 4]
brute force(a, 12)  = [3, 4]
twoSum(a, 100)      = null
*/
