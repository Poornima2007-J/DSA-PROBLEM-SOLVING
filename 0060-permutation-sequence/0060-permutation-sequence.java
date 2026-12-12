class Solution {
    public String getPermutation(int n, int k) {
        int fac=1;
        List<Integer> num=new ArrayList<>();
        for(int i=1;i<n;i++){
            fac=fac*i;
            num.add(i);
        }
        num.add(n); //add the last num

        k=k-1;
        StringBuilder ans=new StringBuilder();

        while(true){
            int idx = k / fac;
            ans.append(num.get(idx));
            num.remove(idx);

           
            if (num.size() == 0) {
                break;
            }

           //update k and fac for next position
            k = k % fac;
            fac = fac / num.size();


        }

        return ans.toString();
        
    }
   
}