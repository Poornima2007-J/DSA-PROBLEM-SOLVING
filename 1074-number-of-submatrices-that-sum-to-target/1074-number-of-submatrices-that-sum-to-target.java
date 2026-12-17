import java.util.HashMap;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int totalCount = 0;

        
        for (int top = 0; top < rows; top++) {
            int[] colSum = new int[cols];

           
            for (int bottom = top; bottom < rows; bottom++) {
                
                
                for (int c = 0; c < cols; c++) {
                    colSum[c] += matrix[bottom][c];
                }

                
                totalCount += subarraySum(colSum, target);
            }
        }

        return totalCount;
    }

   
    private int subarraySum(int[] colsum, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : colsum) {
            prefixSum += num;
            int required=prefixSum-target;

            if (map.containsKey(required)) {
                count += map.get(required);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}
