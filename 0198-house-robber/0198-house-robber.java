class Solution {
    public int rob(int[] nums) { 
       int n = nums.length;
       int[] t= new int[n+1];
       //t[i]= max stolen money till i house
       Arrays.fill(t,0);
       //no house
       t[0]=0;
       //1 house : i=1
       t[1]=nums[0];
       for( int i=2; i<=n;i++){
        int steal = nums[i-1]+t[i-2];
        int skip =t[i-1];
        t[i]=Math.max(steal, skip);
       }
       return t[n];
    }
}