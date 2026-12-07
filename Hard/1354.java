/*
1354. Construct Target Array With Multiple Sums
https://leetcode.com/problems/construct-target-array-with-multiple-sums/

Approach:
1. Use a max heap (priority queue) to keep track of the largest element in the target array.
2. Calculate the sum of all elements in the target array.
3. While the largest element is greater than 1:
   a. Remove the largest element from the heap.
   b. Calculate the sum of the rest of the elements (sum - largest).
c. If the rest of the elements sum is 0, return false (cannot construct the target array).
   d. If the rest of the elements sum is 1, return true (can construct the target array).
   e. If the largest element is less than the sum of the rest of the elements or less than the number of elements, return false (cannot construct the target array).
   f. Calculate the previous value of the largest element using modulo operation (largest % rest).
   g. If the previous value is 0, return false (cannot construct the target array).
   h. Update the sum by replacing the largest element with its previous value and add the previous value back to the heap.
4. If all elements are reduced to 1, return true (can construct the target array).
 */

import java.util.*;
class Solution {
    public boolean isPossible(int[] target) {
        int n=target.length;
        long sum=0;
        PriorityQueue<Long> pq=new PriorityQueue<>(
            Collections.reverseOrder());
        for(int i=0;i<n;i++)
        {
            sum+=target[i];
            pq.offer((long)target[i]);
        }
        
        while(pq.peek()>1)
        {
            long largest=pq.poll();
            long rest=sum-largest;

            if(rest==0)
                return false;
            if(rest==1)
                return true;
            if(largest<rest || largest<n)
                return false;
                
            long prev=largest%rest;
            if(prev==0)
                return false;
                
            sum=sum-largest+prev;
            pq.offer((long)prev);
        }
        return true;
    }
}