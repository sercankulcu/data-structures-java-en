// Three probing methods in open addressing: linear, quadratic and double hashing.
// The same keys are inserted in order into an empty table of N = 13 slots.
public class ProbingMethods {

    // Linear probing: h, h+1, h+2, ...
    static int linearPut(Integer[] table, int k) {
        int N = table.length;
        int h = Math.floorMod(k, N);          // home slot
        for (int i = 0; i < N; i++) {
            int j = (h + i) % N;
            if (table[j] == null) {           // empty?
                table[j] = k;
                return j;
            }                                 // occupied: i++
        }
        return -1;                            // no slot found
    }

    // Quadratic probing: h, h+1, h+4, h+9, ... (may not try every slot)
    static int quadraticPut(Integer[] table, int k) {
        int N = table.length;
        int h = Math.floorMod(k, N);
        for (int i = 0; i < N; i++) {
            int j = (h + i * i) % N;
            if (table[j] == null) {
                table[j] = k;
                return j;
            }
        }
        return -1;
    }

    // Double hashing: h, h+d, h+2d, ...  d = 7 - k mod 7 (1..7, never 0)
    static int doubleHashPut(Integer[] table, int k) {
        int N = table.length;
        int h = Math.floorMod(k, N);
        int d = 7 - Math.floorMod(k, 7);      // step
        for (int i = 0; i < N; i++) {
            int j = (h + i * d) % N;
            if (table[j] == null) {
                table[j] = k;
                return j;
            }
        }
        return -1;
    }

    static void print(Integer[] table) {
        StringBuilder line = new StringBuilder(" ");
        for (int j = 0; j < table.length; j++) {
            line.append(" ").append(j).append(":").append(table[j] == null ? "-" : table[j]);
        }
        System.out.println(line);
    }

    public static void main(String[] args) {
        int[] keys = {18, 41, 22, 44, 59, 32, 31, 73};
        String[] names = {"Linear probing", "Quadratic probing", "Double hashing"};

        for (int m = 0; m < 3; m++) {
            Integer[] table = new Integer[13];
            StringBuilder slots = new StringBuilder();
            for (int k : keys) {
                int j = m == 0 ? linearPut(table, k)
                      : m == 1 ? quadraticPut(table, k)
                      : doubleHashPut(table, k);
                slots.append(" ").append(k).append("->").append(j == -1 ? "no slot" : String.valueOf(j));
            }
            System.out.println(names[m] + ":" + slots);
            print(table);
        }
    }
}

/* Expected output:
Linear probing: 18->5 41->2 22->9 44->6 59->7 32->8 31->10 73->11
  0:- 1:- 2:41 3:- 4:- 5:18 6:44 7:59 8:32 9:22 10:31 11:73 12:-
Quadratic probing: 18->5 41->2 22->9 44->6 59->7 32->10 31->1 73->8
  0:- 1:31 2:41 3:- 4:- 5:18 6:44 7:59 8:73 9:22 10:32 11:- 12:-
Double hashing: 18->5 41->2 22->9 44->10 59->7 32->6 31->0 73->8
  0:31 1:- 2:41 3:- 4:- 5:18 6:32 7:59 8:73 9:22 10:44 11:- 12:-
*/
