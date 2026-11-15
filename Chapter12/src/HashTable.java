// Hash table with separate chaining: each bucket holds the first node of a linked list.
// When the load factor threshold is exceeded, the table grows to about twice its size.
public class HashTable {

    private static final double LOAD_THRESHOLD = 0.75; // the same threshold as Java's HashMap

    private HashNode[] buckets;     // first nodes of the chains
    private int numBuckets, size;

    public HashTable(int capacity) {
        this.numBuckets = capacity;
        this.buckets = new HashNode[capacity];
        this.size = 0;
    }

    // Singly linked list node: key + value + next
    private static class HashNode {
        private Integer key;
        private String value;
        private HashNode next;

        public HashNode(Integer key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Bucket index: key % buckets.length can be negative, floorMod always gives 0..N-1.
    // Math.abs(h) % N is not safe either: Math.abs(Integer.MIN_VALUE) is negative.
    private int getBucketIndex(Integer key) {
        int h = key.hashCode();  // for Integer, the number itself
        return Math.floorMod(h, buckets.length);
    }

    public void put(Integer key, String value) {
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        while (head != null) {    // is the key in the chain?
            if (head.key.equals(key)) {
                head.value = value;  // if so, only update the value
                return;
            }
            head = head.next;
        }
        size++;
        HashNode node = new HashNode(key, value);
        node.next = buckets[bucketIndex];
        buckets[bucketIndex] = node;   // add at the front of the chain: O(1)

        // If the load factor (lambda = n / N) exceeds the threshold, grow the table
        double loadFactor = (double) size / numBuckets;
        if (loadFactor > LOAD_THRESHOLD) {
            System.out.printf("lambda = %d/%d = %.2f > %.2f -> resize%n",
                    size, numBuckets, loadFactor, LOAD_THRESHOLD);
            print();
            resize();
        }
    }

    public String get(Integer key) {
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        while (head != null) {   // only one bucket is scanned
            if (head.key.equals(key)) {
                return head.value;       // found
            }
            head = head.next;
        }
        return null;                     // no such key
    }

    public String remove(Integer key) {
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        HashNode prev = null;            // unlinking a node needs its predecessor
        while (head != null && !head.key.equals(key)) {
            prev = head;
            head = head.next;
        }
        if (head == null) {
            return null;                 // no such key
        }
        size--;
        if (prev != null) {              // middle or end
            prev.next = head.next;
        } else {                         // front
            buckets[bucketIndex] = head.next;
        }
        return head.value;
    }

    // A new array (2N + 1 buckets) is allocated and every pair is rehashed: O(n)
    private void resize() {
        HashNode[] old = buckets;
        int newN = 2 * old.length + 1;
        buckets = new HashNode[newN];
        size = 0;                        // put counts every pair again
        numBuckets = newN;               // if forgotten, the load factor is computed wrongly
        for (HashNode head : old) {      // each old bucket
            while (head != null) {
                put(head.key, head.value);
                head = head.next;
            }
        }
    }

    // Print every bucket with its chain
    public void print() {
        for (int i = 0; i < buckets.length; i++) {
            StringBuilder line = new StringBuilder("  bucket " + i + ":");
            for (HashNode n = buckets[i]; n != null; n = n.next) {
                line.append(" ").append(n.key).append("=").append(n.value);
                if (n.next != null) {
                    line.append(" ->");
                }
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Separate chaining, N = 10 ===");
        HashTable table = new HashTable(10);
        table.put(105, "Murat");
        table.put(21, "Leyla");
        table.put(41, "Sena");     // same bucket as 21 (1): collision
        table.put(21, "Ali");      // update: "Leyla" -> "Ali"
        table.print();
        System.out.println("size = " + table.getSize());
        System.out.println("getBucketIndex(-7) = " + table.getBucketIndex(-7)
                + "  (whereas -7 % 10 = " + (-7 % 10) + ")");

        System.out.println("get(105) = " + table.get(105));
        System.out.println("get(21)  = " + table.get(21));
        System.out.println("get(88)  = " + table.get(88));

        System.out.println("remove(21)  = " + table.remove(21));   // from the middle of the chain
        System.out.println("remove(105) = " + table.remove(105));  // from the front of the chain
        System.out.println("remove(88)  = " + table.remove(88));   // absent
        System.out.println("size = " + table.getSize() + ", empty? " + table.isEmpty());

        System.out.println();
        System.out.println("=== Resizing, N = 5 ===");
        HashTable small = new HashTable(5);
        small.put(12, "Ece");
        small.put(7, "Can");
        small.put(20, "Ada");
        small.put(33, "Efe");      // lambda = 4/5 = 0.80 > 0.75
        System.out.println("New table (N = 11), size = " + small.getSize() + ":");
        small.print();
        System.out.println("get(12) = " + small.get(12));
    }
}

/* Expected output:
=== Separate chaining, N = 10 ===
  bucket 0:
  bucket 1: 41=Sena -> 21=Ali
  bucket 2:
  bucket 3:
  bucket 4:
  bucket 5: 105=Murat
  bucket 6:
  bucket 7:
  bucket 8:
  bucket 9:
size = 3
getBucketIndex(-7) = 3  (whereas -7 % 10 = -7)
get(105) = Murat
get(21)  = Ali
get(88)  = null
remove(21)  = Ali
remove(105) = Murat
remove(88)  = null
size = 1, empty? false

=== Resizing, N = 5 ===
lambda = 4/5 = 0.80 > 0.75 -> resize
  bucket 0: 20=Ada
  bucket 1:
  bucket 2: 7=Can -> 12=Ece
  bucket 3: 33=Efe
  bucket 4:
New table (N = 11), size = 4:
  bucket 0: 33=Efe
  bucket 1: 12=Ece
  bucket 2:
  bucket 3:
  bucket 4:
  bucket 5:
  bucket 6:
  bucket 7: 7=Can
  bucket 8:
  bucket 9: 20=Ada
  bucket 10:
get(12) = Ece
*/
