class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k){
    if(k<0){
            return 0;
        }
        int l=0, r=0, sum=0,count=0;
        int n=nums.length;
        while(r<n){
            sum=sum+(nums[r]%2);
            while(sum>k){
                sum=sum-(nums[l]%2);
                l++;
            }
            count=count+(r-l+1);
            r++;
        }
        return count;
        }
        

}