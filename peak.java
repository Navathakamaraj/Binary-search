class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        int s=0,e=nums.length-1;int m=0;
    while(s<e){
         m=(s+e)/2;
          if(nums[m]>nums[m+1]){
            e=m;
          }
          else{
            s=m+1;
          }

        }
       if(s!=nums.length)
        return s;

        return -1;
    }
}