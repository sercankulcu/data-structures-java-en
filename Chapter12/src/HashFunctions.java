import java.util.zip.CRC32;

// Hash code + compression: sample hash functions, negative-code pitfalls and the HashMap index.
public class HashFunctions {

    // Modulus (division remainder): floorMod gives 0..arraySize-1 even for a negative key
    static int modulusHash(int key, int arraySize) {
        return Math.floorMod(key, arraySize);
    }

    static long crc32Hash(String key) {
        CRC32 crc = new CRC32();
        crc.update(key.getBytes());
        return crc.getValue();
    }

    // The XOR form of DJB2; the result can be negative
    static int djb2Hash(String s) {
        int h = 5381;
        for (int i = 0; i < s.length(); i++) {
            h = (h * 33) ^ s.charAt(i);
        }
        return h;
    }

    // Same calculation as String.hashCode(): sum of s[i] * 31^(n-1-i)
    static int hash(String s) {
        int h = 0;
        for (int i = 0; i < s.length(); i++) {
            h = 31 * h + s.charAt(i);
        }
        return h;
    }

    // Java HashMap's bucket index (n = 2^k): mix in the high bits, take the low k bits
    static int index(Object key, int n) {
        int h = key.hashCode();
        int m = h ^ (h >>> 16);
        return m & (n - 1);
    }

    public static void main(String[] args) {
        // Hash code + compression
        int code = hash("Ali");
        System.out.println("hash(\"Ali\") = " + code + ", String.hashCode = " + "Ali".hashCode()
                + ", floorMod(code, 13) = " + Math.floorMod(code, 13));
        System.out.println("\"abc\".hashCode() = " + "abc".hashCode());
        System.out.println("crc32Hash(\"Ali\") = " + crc32Hash("Ali"));
        System.out.println("djb2Hash(\"Ali\") = " + djb2Hash("Ali")
                + ", djb2Hash(\"Giresun Universitesi\") = " + djb2Hash("Giresun Universitesi"));

        // A 10-cell table with modulusHash
        Integer[] table = new Integer[10];
        for (int k : new int[]{5, 1, 10, 26, 99}) {
            int j = modulusHash(k, table.length);
            table[j] = k;
        }
        System.out.println("modulusHash table: " + java.util.Arrays.toString(table));

        // N = 10 versus N = 11 (prime): multiples of 10
        System.out.println("k   mod 10  mod 11");
        for (int k = 10; k <= 50; k += 10) {
            System.out.printf("%-3d %-7d %d%n", k, k % 10, k % 11);
        }

        // Negative hash code pitfalls
        System.out.println("-7 % 10 = " + (-7 % 10) + ", floorMod(-7, 10) = " + Math.floorMod(-7, 10));
        int smallest = "polygenelubricants".hashCode();   // exactly Integer.MIN_VALUE
        System.out.println("\"polygenelubricants\".hashCode() = " + smallest);
        System.out.println("Math.abs(code) % 10 = " + Math.abs(smallest) % 10
                + " (negative!), floorMod(code, 10) = " + Math.floorMod(smallest, 10));

        // HashMap: without mixing, all three would collide in bucket 1
        for (int k : new int[]{1, 65537, 131073}) {
            System.out.println(k + " -> " + index(k, 16) + "  (without mixing: " + (k & 15) + ")");
        }
    }
}

/* Expected output:
hash("Ali") = 65918, String.hashCode = 65918, floorMod(code, 13) = 8
"abc".hashCode() = 96354
crc32Hash("Ali") = 1933558706
djb2Hash("Ali") = 193442657, djb2Hash("Giresun Universitesi") = -1020405258
modulusHash table: [10, 1, null, null, null, 5, 26, null, null, 99]
k   mod 10  mod 11
10  0       10
20  0       9
30  0       8
40  0       7
50  0       6
-7 % 10 = -7, floorMod(-7, 10) = 3
"polygenelubricants".hashCode() = -2147483648
Math.abs(code) % 10 = -8 (negative!), floorMod(code, 10) = 2
1 -> 1  (without mixing: 1)
65537 -> 0  (without mixing: 1)
131073 -> 3  (without mixing: 1)
*/
