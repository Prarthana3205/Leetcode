// 2073. Time Needed to Buy Tickets
// https://leetcode.com/problems/time-needed-to-buy-tickets/

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int ans=0;
        int n=tickets.length;
        for(int i=0;i<n;i++)
                ans+=(i<=k)?Math.min(tickets[i],tickets[k]):Math.min(tickets[i],tickets[k]-1);
        return ans;
    }
}

// Person before Person k will buy tickets until they have bought all their tickets or Person k has bought all their tickets.
// Person after Person k will always have to wait for Person k to finish buying tickets, so they will buy tickets until Person k has bought all their tickets or they have bought all their tickets.
// So they will have a chance 1 less than Person k