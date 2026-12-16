import java.util.HashMap;

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); 
        
        int oddCount = 0; 
        int totalSubarrays = 0;
        
        for (int i = 0; i < nums.length; i++) {
           
            oddCount += nums[i] % 2;
            
            int required=oddCount-k;
            if (map.containsKey(required)) {
                totalSubarrays += map.get(required);
            }
            
           
            map.put(oddCount, map.getOrDefault(oddCount, 0) + 1);
        }
        
        return totalSubarrays;
    }
}
