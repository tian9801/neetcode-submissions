class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        
        // The max speed needed is the size of the largest pile
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (canFinish(piles, h, mid)) {
                right = mid; // Try a slower speed
            } else {
                left = mid + 1; // Too slow, need to eat faster
            }
        }
        
        return left;
    }
    
    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0; // Use long to prevent integer overflow
        for (int pile : piles) {
            // Equivalent to Math.ceil((double) pile / speed) using integer math
            hours += (pile + speed - 1) / speed;
        }
        return hours <= h;
    }
}