// 1046. Last Stone Weight
// https://leetcode.com/problems/last-stone-weight/

import java.util.*;
class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(
            (a,b)->b-a // Max Heap
        );
        for(int stone:stones)
            pq.offer(stone);
        
        while(pq.size()>1)
        {
            int num1=pq.poll();
            int num2=pq.poll();
            if(num1!=num2)
                pq.offer(num1-num2);
        }
        return (pq.isEmpty())?0:pq.poll();
    }
}