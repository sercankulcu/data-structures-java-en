import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Towers of Hanoi: move n disks from A to C, using B as the helper peg.
 * Only the top disk moves in each step; a larger disk may not go on a smaller one.
 * The number of moves needed is 2^n - 1.
 *
 * 1. Recursive solution: the call stack keeps the pending calls.
 * 2. Solution with a stack: does the same work with an explicit task stack.
 */
public class TowersOfHanoi {

    // Recursive: from, via (helper), to; each line is "disk: from -> to"
    static void hanoi(int n, char from, char via, char to) {
        if (n == 1) {
            System.out.println("1: " + from + " -> " + to);
            return;
        }
        hanoi(n - 1, from, to, via);
        System.out.println(n + ": " + from + " -> " + to);
        hanoi(n - 1, via, from, to);
    }

    // Task: move n disks from peg 'from' to peg 'to' via 'via'
    record Task(int n, char from, char via, char to) {}

    static void hanoi(int n) {
        Deque<Task> stack = new ArrayDeque<>();
        stack.push(new Task(n, 'A', 'B', 'C'));
        while (!stack.isEmpty()) {
            Task t = stack.pop();
            if (t.n() == 1)
                System.out.println(t.from() + " -> " + t.to());
            else {                       // in reverse order: the first job goes on top
                stack.push(new Task(t.n() - 1, t.via(), t.from(), t.to()));
                stack.push(new Task(1, t.from(), t.via(), t.to()));
                stack.push(new Task(t.n() - 1, t.from(), t.to(), t.via()));
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Recursive (3 disks):");
        hanoi(3, 'A', 'B', 'C');
        System.out.println("With a stack (3 disks):");
        hanoi(3);
    }
}

/* Expected output:
Recursive (3 disks):
1: A -> C
2: A -> B
1: C -> B
3: A -> C
1: B -> A
2: B -> C
1: A -> C
With a stack (3 disks):
A -> C
A -> B
C -> B
A -> C
B -> A
B -> C
A -> C
*/
