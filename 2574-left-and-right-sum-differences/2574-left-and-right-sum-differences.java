class Solution {
    public int[] leftRightDifference(int[] nums) {
        int totalSum=0;

        for(int i=0;i<nums.length;i++){
            totalSum+=nums[i];  
        }
        int n=nums.length;
       int[] leftSum=new int[n];
        for(int i=1;i<nums.length;i++){
            leftSum[i]=leftSum[i-1]+nums[i-1];
        }
        System.out.print(Arrays.toString(leftSum));
        int[] rightSum=new int[n];
        for(int i=0;i<n;i++){
            rightSum[i]=totalSum-leftSum[i]-nums[i];
        }
        System.out.print(Arrays.toString(rightSum));
        for(int i=0;i<n;i++){
            nums[i]=Math.abs(leftSum[i]-rightSum[i]);
        }
        return nums;
        
    }
}