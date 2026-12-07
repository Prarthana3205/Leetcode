/* 
373. Find K Pairs with Smallest Sums
https://leetcode.com/problems/find-k-pairs-with-smallest-sums/description/

Approach: Imagine a matrix with rows as nums 1 and columns as nums 2. The sum of these elements in the matrix will be in increasing order across the rows as well as the columns.
We can use a min-heap to keep track of the smallest sum pairs. We can add the first element of each row to the min-heap and 
then pop the smallest element from the heap and add the next element from the same row to the heap because we know it will be the next smallest sum.
 We can repeat this process until we have k pairs or the heap is empty.
*/

import java.util.*;
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> res=new ArrayList<>();
        PriorityQueue<int[]> pq=new PriorityQueue<>(
            (a,b)->(Integer.compare(nums1[a[0]]+nums2[a[1]],nums1[b[0]]+nums2[b[1]]))
        );

        for(int i=0;i<Math.min(k,nums1.length);i++)
            pq.offer(new int[]{i,0}); // Adding indices pair from every row

        while(k>0 && !pq.isEmpty())
        {
            int[] curr=pq.poll();
            int i=curr[0];
            int j=curr[1];
            res.add(Arrays.asList(nums1[i],nums2[j]));
            if(j+1<nums2.length)
                pq.offer(new int[]{i,j+1});
            k--;
        }
        return res;   
    }
}