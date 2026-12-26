import java.util.Arrays;

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int  n= mat.length;
       
        int[][] rowStrength = new int[n][2];

        for (int i = 0; i < n; i++) {
            rowStrength[i][0] = countSoldiers(mat[i]);
            rowStrength[i][1] = i;
        }

      
        Arrays.sort(rowStrength, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return a[1] - b[1];
        });

        
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = rowStrength[i][1];
        }
        return result;
    }

    private int countSoldiers(int[] row) {
        int low = 0;
        int high = row.length - 1;
        int ans = row.length; 

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] == 0) {
                ans = mid;     
                high = mid - 1;
            } else {
                low = mid + 1; 
            }
        }
        return ans;
    }
}
