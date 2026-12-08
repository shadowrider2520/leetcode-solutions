import java.util.PriorityQueue;

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        PriorityQueue<Integer> minGreed = new PriorityQueue<>();
        PriorityQueue<Integer> minCookies = new PriorityQueue<>();

        for (int greed : g) {
            minGreed.offer(greed);
        }
        for (int size : s) {
            minCookies.offer(size);
        }

        int contentChildren = 0;

        while (!minGreed.isEmpty() && !minCookies.isEmpty()) {
            if (minCookies.peek() >= minGreed.peek()) {
                minGreed.poll();
                minCookies.poll();
                contentChildren++;
            } else {
                minCookies.poll();
            }
        }

        return contentChildren;
    }
}
