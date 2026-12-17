import java.util.*;

class Solution {
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, 1L); 
        
        long totalSubarrays = 0;
        int prefixCount = 0;
        
        for (int num : nums) {
            // 1. Convert to 1 if condition matches, else 0
            if (num % modulo == k) {
                prefixCount++;
            }
            
            // 2. Current remainder
            int currentRem = prefixCount % modulo;
            
            // 3. Find needed previous remainder
            int neededRem = (currentRem - (k % modulo) + modulo) % modulo;
            
          if(map.containsKey(neededRem))
            totalSubarrays += map.get(neededRem);
            
           
            map.put(currentRem, map.getOrDefault(currentRem, 0L) + 1L);
        }
        
        return totalSubarrays;
    }
}
