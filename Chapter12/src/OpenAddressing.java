// Hash table with open addressing (linear probing).
// A removed slot gets the DEFUNCT marker instead of null, so the probe chain is not broken.
public class OpenAddressing {

    // Key-value pair stored in a slot
    private static class Entry {
        private final int key;
        private String value;

        Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final Entry DEFUNCT = new Entry(0, null); // removed marker (a single object)

    private final Entry[] table;
    private final int N;          // number of slots
    private int size;             // number of pairs in the table

    public OpenAddressing(int N) {
        this.N = N;
        this.table = new Entry[N];
    }

    // The step shared by search and insertion.
    // If found, the slot index (>= 0); if not, -(avail + 1): avail = first empty/DEFUNCT slot to insert into.
    private int findSlot(int k) {
        int h = Math.floorMod(k, N), avail = -1;
        for (int i = 0; i < N; i++) {
            int j = (h + i) % N;              // linear probing
            if (table[j] == null || table[j] == DEFUNCT) {
                if (avail == -1) avail = j;   // keep the first available slot
                if (table[j] == null) break;  // truly empty: k cannot be further on
            } else if (table[j].key == k) {
                return j;                     // found
            }
        }
        if (avail == -1) {
            return -(N + 1);  // table completely full: -(avail + 1) would give 0 here and look like "found"
        }
        return -(avail + 1);
    }

    public String get(int k) {
        int j = findSlot(k);
        return j >= 0 ? table[j].value : null;
    }

    public void put(int k, String value) {
        int j = findSlot(k);
        if (j >= 0) {                 // key exists: update
            table[j].value = value;
            return;
        }
        int slot = -(j + 1);
        if (slot == N) {
            throw new IllegalStateException("Table full, could not insert " + k);
        }
        table[slot] = new Entry(k, value);
        size++;
    }

    public String remove(int k) {
        int j = findSlot(k);
        if (j < 0) {
            return null;              // no such key
        }
        String old = table[j].value;
        table[j] = DEFUNCT;           // NOT null: the probe chain is kept
        size--;
        return old;
    }

    public int getSize() {
        return size;
    }

    // Print the table slot by slot: "-" empty, "X" removed
    public void print() {
        StringBuilder line = new StringBuilder(" ");
        for (int j = 0; j < N; j++) {
            String cell = table[j] == null ? "-" : table[j] == DEFUNCT ? "X" : String.valueOf(table[j].key);
            line.append(" ").append(j).append(":").append(cell);
        }
        System.out.println(line);
    }

    public static void main(String[] args) {
        OpenAddressing t = new OpenAddressing(13);
        for (int k : new int[]{18, 41, 22, 44, 59, 32, 31, 73}) {
            t.put(k, "v" + k);
        }
        System.out.println("Table after linear probing (N = 13):");
        t.print();

        System.out.println("remove(44) = " + t.remove(44));
        t.print();
        System.out.println("get(32) = " + t.get(32) + "  (X at 6 skipped, found at 8)");
        System.out.println("get(44) = " + t.get(44));

        t.put(57, "v57");             // 5..11 occupied, 12 empty: goes into the first available slot, 6
        System.out.println("after put(57):");
        t.print();
        System.out.println("size = " + t.getSize());

        // Completely full table: the loop ends after N steps, no infinite loop
        OpenAddressing full = new OpenAddressing(3);
        full.put(1, "a");
        full.put(2, "b");
        full.put(3, "c");
        System.out.println("get(4) on a full table = " + full.get(4));
        try {
            full.put(4, "d");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/* Expected output:
Table after linear probing (N = 13):
  0:- 1:- 2:41 3:- 4:- 5:18 6:44 7:59 8:32 9:22 10:31 11:73 12:-
remove(44) = v44
  0:- 1:- 2:41 3:- 4:- 5:18 6:X 7:59 8:32 9:22 10:31 11:73 12:-
get(32) = v32  (X at 6 skipped, found at 8)
get(44) = null
after put(57):
  0:- 1:- 2:41 3:- 4:- 5:18 6:57 7:59 8:32 9:22 10:31 11:73 12:-
size = 8
get(4) on a full table = null
Error: Table full, could not insert 4
*/
