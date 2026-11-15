import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Multiset<E> {

    private final Map<E, Integer> counts = new HashMap<>(); // element -> counter
    private int n = 0;                                      // number of elements, repeats included

    // Added with counter 1 if absent, otherwise the counter grows by 1
    public void add(E e) {
        counts.merge(e, 1, Integer::sum);
        n++;
    }

    // How many times is e present? (0 if absent)
    public int count(E e) {
        return counts.getOrDefault(e, 0);
    }

    // Decreases the counter by 1; if it would hit 0, the entry is deleted completely
    public boolean remove(E e) {
        Integer c = counts.get(e);
        if (c == null) return false;  // e is absent
        if (c == 1) counts.remove(e); // counter would hit 0: delete the entry
        else counts.put(e, c - 1);
        n--;
        return true;
    }

    public int size() {
        return n;
    }

    @Override
    public String toString() {
        return counts.toString();
    }

    // Multimap: one key maps to several values
    static class Multimap {
        private final Map<String, List<String>> m = new HashMap<>();

        void put(String k, String v) { // create an empty list if absent
            m.computeIfAbsent(k, x -> new ArrayList<>()).add(v);
        }

        List<String> get(String k) {
            return m.getOrDefault(k, List.of());
        }
    }

    public static void main(String[] args) {
        Multiset<String> c = new Multiset<>();
        c.add("a");
        c.add("b");
        c.add("a"); // a Set would not change; here the counter becomes 2
        c.add("c");
        System.out.println("M = " + c + ", size = " + c.size());   // {a=2, b=1, c=1}, 4
        System.out.println("count(\"a\") = " + c.count("a"));     // 2
        System.out.println("remove(\"a\") = " + c.remove("a"));  // counter drops to 1
        System.out.println("remove(\"b\") = " + c.remove("b"));  // entry deleted
        System.out.println("remove(\"x\") = " + c.remove("x"));  // absent: false
        System.out.println("count(\"b\") = " + c.count("b"));     // 0
        System.out.println("M = " + c + ", size = " + c.size());   // {a=1, c=1}, 2

        // Sample problem: the letters of the word "kayak"
        Multiset<Character> letters = new Multiset<>();
        for (char ch : "kayak".toCharArray())
            letters.add(ch);
        System.out.println("\nkayak: count('a') = " + letters.count('a') + ", size() = " + letters.size()); // 2, 5

        // Multimap: course -> students
        Multimap courses = new Multimap();
        courses.put("CS201", "Ann");
        courses.put("CS201", "Dana");
        courses.put("CS201", "Ben");
        courses.put("CS203", "Dana");
        courses.put("MATH101", "Ben");
        courses.put("MATH101", "Carol");
        System.out.println("\nget(\"CS201\") = " + courses.get("CS201"));   // [Ann, Dana, Ben]
        System.out.println("get(\"PHYS101\") = " + courses.get("PHYS101")); // []
    }
}

/* Expected output:
M = {a=2, b=1, c=1}, size = 4
count("a") = 2
remove("a") = true
remove("b") = true
remove("x") = false
count("b") = 0
M = {a=1, c=1}, size = 2

kayak: count('a') = 2, size() = 5

get("CS201") = [Ann, Dana, Ben]
get("PHYS101") = []
*/
