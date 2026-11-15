import java.util.ArrayList;
import java.util.List;

public class UnionIntersection {

    // Union and intersection of two sets kept as sorted arrays (two pointers).
    // Works in a single pass, like the merge step of merge sort: O(n + m)
    static void unionIntersection(int[] a, int[] b, List<Integer> uni, List<Integer> both) {
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) uni.add(a[i++]);       // only in a
            else if (a[i] > b[j]) uni.add(b[j++]);  // only in b
            else {                                  // common element
                uni.add(a[i]);
                both.add(a[i]);
                i++;
                j++;
            }
        }
        while (i < a.length) uni.add(a[i++]);  // rest of a
        while (j < b.length) uni.add(b[j++]);  // rest of b
    }

    // Difference A - B with the same method: elements of a that are not in b
    static List<Integer> difference(int[] a, int[] b) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) result.add(a[i++]);  // not in b
            else if (a[i] > b[j]) j++;
            else { i++; j++; }                    // common: skipped
        }
        while (i < a.length) result.add(a[i++]);
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9}; // must be sorted and without repeats
        int[] b = {3, 4, 5, 8};

        List<Integer> uni = new ArrayList<>();
        List<Integer> both = new ArrayList<>();
        unionIntersection(a, b, uni, both);

        System.out.println("Union          : " + uni);             // [1, 3, 4, 5, 7, 8, 9]
        System.out.println("Intersection   : " + both);            // [3, 5]
        System.out.println("Difference a-b : " + difference(a, b)); // [1, 7, 9]
    }
}

/* Expected output:
Union          : [1, 3, 4, 5, 7, 8, 9]
Intersection   : [3, 5]
Difference a-b : [1, 7, 9]
*/
