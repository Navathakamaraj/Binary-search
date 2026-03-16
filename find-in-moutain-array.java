class Solution {
    public int findInMountainArray(int t, MountainArray nums) {
        int s = 0, e = nums.length() - 1;

        // Find peak
        while (s < e) {
            int m = (s + e) / 2;

            if (nums.get(m) > nums.get(m + 1)) {
                e = m;
            } else {
                s = m + 1;
            }
        }

        
        int f = binary(nums, 0, s, t);
        if (f != -1)
            return f;

        return binary1(nums, s + 1, nums.length() - 1, t);
    }

    int binary(MountainArray nums, int s, int e, int target) {
        while (s <= e) {
            int m = (s + e) / 2;
            int val = nums.get(m);

            if (val > target) {
                e = m - 1;
            } else if (val < target) {
                s = m + 1;
            } else {
                return m;
            }
        }
        return -1;
    }

    int binary1(MountainArray nums, int s, int e, int target) {
        while (s <= e) {
            int m = (s + e) / 2;
            int val = nums.get(m);

            if (val > target) {
                s = m + 1;
            } else if (val < target) {
                e = m - 1;
            } else {
                return m;
            }
        }
        return -1;
    }
}