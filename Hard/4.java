/*
4. Median of Two Sorted Arrays
https://leetcode.com/problems/median-of-two-sorted-arrays/

Our aim is to find a partition of the two arrays such that the left half contains the smaller elements and the right half contains the larger elements.
 We can achieve this by performing a binary search on the smaller array to find the correct partition point.
 */
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length)
            return findMedianSortedArrays(nums2,nums1);
        int m=nums1.length;
        int n=nums2.length;

        int low=0;
        int high=m;
        int half=(m+n+1)/2;

        while(low<=high)
        {
            // i and j are the partition indexes for nums1 and nums2 respectively.
            // i+j=(m+n+1)/2 => j=(m+n+1)/2-i
            // i+j will make the first half of the combined array
            int i=(low+high)/2;
            int j=half-i;

            int left1=(i==0)?Integer.MIN_VALUE:nums1[i-1]; // left1 is the last element on the left side of the partition in nums1
            int right1=(i==m)?Integer.MAX_VALUE:nums1[i]; // right1 is the first element on the right side of the partition in nums1
            int left2=(j==0)?Integer.MIN_VALUE:nums2[j-1]; // left2 is the last element on the left side of the partition in nums2
            int right2=(j==n)?Integer.MAX_VALUE:nums2[j]; // right2 is the first element on the right side of the partition in nums2

            // left1<=right1 and left2<=right2 are always true because the arrays are sorted.
            if(left1<=right2 && left2<=right1)
            {
                int n1=Math.max(left1,left2); 
                int n2=Math.min(right1,right2);
                return ((m+n)%2==0)?(double)(n1+n2)/2:n1;
            }
            else if(left1>right2) // it means we have a lot of elements in the left half of nums1, so we need to move the partition in nums1 to the left.
                high=i-1;
            else if(left2>right1) //It means to take fewer elements from nums2, so we need to move the partition in nums1 to the right.
                low=i+1;
        }
        return 0.0;
    }
}