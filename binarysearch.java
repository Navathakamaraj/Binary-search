public class binarysearch {
     public int search(int[] nums, int target) {
        int s=0,e=nums.length-1;int m=0;
    while(s<=e){
         m=(s+e)/2;
          if(nums[m]>target){
            e=m-1;
          }
          if(nums[m]<target){
            s=m+1;
          }
          if(nums[m]==target){
            return m;
          }
    }
    return -1;
    }
}

