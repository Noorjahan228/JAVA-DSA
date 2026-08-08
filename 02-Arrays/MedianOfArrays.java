import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] merged = new int[m + n];
        
        System.arraycopy(nums1, 0, merged, 0, m);
        System.arraycopy(nums2, 0, merged, m, n);
        
        Arrays.sort(merged);
        
        int totalLen = merged.length;
        
        if (totalLen % 2 == 1) {
            return (double) merged[totalLen / 2];
        } else {
            int mid1 = merged[totalLen / 2 - 1];
            int mid2 = merged[totalLen / 2];
            return (double) (mid1 + mid2) / 2.0;
        }
    }
}
