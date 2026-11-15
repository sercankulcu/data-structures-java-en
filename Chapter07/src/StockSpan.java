import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
 * The stock span problem:
 * the span of a day is the number of consecutive days, counting back from and including
 * that day, whose price is less than or equal to today's price.
 * The stack keeps the indices of the higher-priced days not yet exceeded.
 * Each index is pushed once and popped at most once -> O(n).
 */
public class StockSpan {

    static int[] span(int[] prices) {
        int[] spans = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0); spans[0] = 1;                 // first day
        for (int i = 1; i < prices.length; i++) {
            while (!stack.isEmpty() &&
                prices[i] >= prices[stack.peek()])
                stack.pop();                         // exceeded days cannot be a boundary
            spans[i] = stack.isEmpty() ? i + 1
                                  : i - stack.peek();
            stack.push(i);
        }
        return spans;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        System.out.println("Prices: " + Arrays.toString(prices));
        System.out.println("Spans : " + Arrays.toString(span(prices)));

        int[] prices2 = {10, 4, 5, 90, 120, 80};
        System.out.println("Prices: " + Arrays.toString(prices2));
        System.out.println("Spans : " + Arrays.toString(span(prices2)));
    }
}

/* Expected output:
Prices: [100, 80, 60, 70, 60, 75, 85]
Spans : [1, 1, 1, 2, 1, 4, 6]
Prices: [10, 4, 5, 90, 120, 80]
Spans : [1, 1, 2, 4, 5, 1]
*/
