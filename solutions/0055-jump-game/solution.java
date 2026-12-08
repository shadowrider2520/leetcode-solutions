import java.util.PriorityQueue;

class Solution {
    public boolean canJump(int[] nums) {
        int target = nums.length - 1;
        int maxReach = 0;

        // Max-heap ordered by furthest reach (i + nums[i]) first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i <= target; i++) {
            if (i > maxReach) {
                return false;
            }

            pq.offer(new int[]{i + nums[i], i});

            int[] best = pq.poll();
            maxReach = Math.max(maxReach, best[0]);

            if (maxReach >= target) {
                return true;
            }
        }

        return true;
    }
}
