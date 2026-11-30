class Solution {
    public int countPrimes(int n) {
       boolean[] p=new boolean[n];
       Arrays.fill(p,true);
       int c=0;
       if (n <= 2) return 0;
       for(int i=2;i<n;i++){
      
        if(p[i]==true){
            c++;
            
            for(int j=i+i;j<n;j+=i){
                p[j]=false;
            }
        }
       }
       return c;
    }

    

}