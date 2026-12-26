import java.util.Arrays;

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int m = potions.length;
        int[] pairs = new int[n];

       
        Arrays.sort(potions);

       
        for (int i = 0; i < n; i++) {
            int firstValidIdx = findFirstValidPotion(potions, spells[i], success);
            pairs[i] = m - firstValidIdx; 
        }

        return pairs;
    }

   
    private int findFirstValidPotion(int[] potions, int spell, long success) {
        int low = 0;
        int high = potions.length - 1;
        int ans = potions.length; 

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long product = (long) spell * potions[mid]; 
            if (product >= success) {
                ans = mid;     
                high = mid - 1;
            } else {
                low = mid + 1;  
            }
        }
        return ans;
    }
}
