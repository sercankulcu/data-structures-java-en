import java.util.BitSet;

public class BitVectorSet {

    // Prints an int mask in the form {..} (universe 0..31)
    static String show(int mask) {
        StringBuilder sb = new StringBuilder("{");
        for (int x = 0; x < 32; x++) {
            if ((mask >> x & 1) == 1) {
                if (sb.length() > 1) sb.append(", ");
                sb.append(x);
            }
        }
        return sb.append("}").toString();
    }

    public static void main(String[] args) {
        // 1) int mask: bit i is 1 <=> i is in the set (U <= 32)
        int a = 0, b = 0;
        for (int x : new int[]{1, 3, 4})
            a |= 1 << x;          // set bit x
        for (int x : new int[]{3, 5})
            b |= 1 << x;
        int uni = a | b;          // union
        int both = a & b;         // intersection
        int diff = a & ~b;        // difference
        boolean has3 = (a >> 3 & 1) == 1; // membership test, O(1)

        System.out.println("a = " + a + " -> " + show(a));             // 26 -> {1, 3, 4}
        System.out.println("b = " + b + " -> " + show(b));             // 40 -> {3, 5}
        System.out.println("a | b  = " + uni + " -> " + show(uni));    // 58 -> {1, 3, 4, 5}
        System.out.println("a & b  = " + both + " -> " + show(both));  // {3}
        System.out.println("a & ~b = " + diff + " -> " + show(diff));  // {1, 4}
        System.out.println("3 in a? " + has3);
        System.out.println("|a| = " + Integer.bitCount(a));            // 3

        // 2) The same operations with java.util.BitSet (the universe may be larger than 32)
        BitSet ba = new BitSet();
        BitSet bb = new BitSet();
        ba.set(1); ba.set(3); ba.set(4);
        bb.set(3); bb.set(5);

        BitSet bUni = (BitSet) ba.clone();  // or/and/andNot modify in place: copy first
        bUni.or(bb);
        BitSet bBoth = (BitSet) ba.clone();
        bBoth.and(bb);
        BitSet bDiff = (BitSet) ba.clone();
        bDiff.andNot(bb);

        System.out.println("\nBitSet union        : " + bUni);   // {1, 3, 4, 5}
        System.out.println("BitSet intersection : " + bBoth);    // {3}
        System.out.println("BitSet difference   : " + bDiff);    // {1, 4}
        System.out.println("get(3) = " + ba.get(3) + ", cardinality() = " + ba.cardinality());
    }
}

/* Expected output:
a = 26 -> {1, 3, 4}
b = 40 -> {3, 5}
a | b  = 58 -> {1, 3, 4, 5}
a & b  = 8 -> {3}
a & ~b = 18 -> {1, 4}
3 in a? true
|a| = 3

BitSet union        : {1, 3, 4, 5}
BitSet intersection : {3}
BitSet difference   : {1, 4}
get(3) = true, cardinality() = 3
*/
