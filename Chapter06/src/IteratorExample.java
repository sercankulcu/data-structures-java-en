import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;

// Iterators: traversing with Iterator, ListIterator and Spliterator.
public class IteratorExample {
	public static void main(String[] args) {
		List<String> names = new ArrayList<>(List.of("Ann", "Tom", "Bob"));

		// 1) Three ways to traverse: indexed for, forEach, Iterator
		System.out.println("--- indexed for ---");
		int n = names.size();
		for (int i = 0; i < n; i++) {
			System.out.println(i + ": " + names.get(i));
		}
		System.out.println("--- forEach ---");
		names.forEach(System.out::println);
		System.out.println("--- Iterator ---");
		Iterator<String> iterator = names.iterator();
		while (iterator.hasNext()) {
			String name = iterator.next();
			System.out.println(name);
		}
		try {
			iterator.next();   // the cursor is at the end
		} catch (NoSuchElementException e) {
			System.out.println("One more next() -> NoSuchElementException");
		}

		// 2) ListIterator: forward first, then backward with the same iterator
		System.out.println("--- ListIterator forward and backward ---");
		ListIterator<String> li = names.listIterator();
		while (li.hasNext()) {
			System.out.println(li.next());
		}
		// the cursor is now at the end: traverse backward
		while (li.hasPrevious()) {
			System.out.println(li.previous());
		}

		// 3) set / add / remove while traversing with a ListIterator
		System.out.println("--- ListIterator set, add, remove ---");
		ListIterator<String> it = names.listIterator();
		it.next();            // "Ann"
		it.next();            // "Tom"
		it.set("TOM");        // the element returned last changes
		System.out.println(names);   // [Ann, TOM, Bob]
		it.add("Alice");      // inserted before the cursor
		System.out.println(names);   // [Ann, TOM, Alice, Bob]
		System.out.println("previous() -> " + it.previous());   // Alice
		it.remove();          // the element returned last ("Alice") is removed
		System.out.println(names);   // [Ann, TOM, Bob]
		try {
			it.remove();      // a second remove with no next/previous in between
		} catch (IllegalStateException e) {
			System.out.println("Second remove() -> IllegalStateException");
		}

		// 4) Spliterator: split in two with trySplit, process piece by piece with tryAdvance
		System.out.println("--- Spliterator ---");
		List<String> words = new ArrayList<>(List.of("Java", "Python", "C++", "Go"));
		Spliterator<String> a = words.spliterator();
		Spliterator<String> b = a.trySplit();   // b: first half [0, 2), a: [2, 4)
		System.out.println("part b:");
		while (b.tryAdvance(System.out::println)) {
			// each call processes one element
		}
		System.out.println("part a:");
		while (a.tryAdvance(System.out::println)) {
			// each call processes one element
		}
	}
}

/* Expected output:
--- indexed for ---
0: Ann
1: Tom
2: Bob
--- forEach ---
Ann
Tom
Bob
--- Iterator ---
Ann
Tom
Bob
One more next() -> NoSuchElementException
--- ListIterator forward and backward ---
Ann
Tom
Bob
Bob
Tom
Ann
--- ListIterator set, add, remove ---
[Ann, TOM, Bob]
[Ann, TOM, Alice, Bob]
previous() -> Alice
[Ann, TOM, Bob]
Second remove() -> IllegalStateException
--- Spliterator ---
part b:
Java
Python
part a:
C++
Go
*/
