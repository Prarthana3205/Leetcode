// 1700. Number of Students Unable to Eat Lunch
// https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/

// Instead of simulating the queue we can just count the number of students who prefer each type of sandwich.
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] freq=new int[2];
        for(int student:students)
            freq[student]++;
        
        for(int sandwich:sandwiches)
        {
            if(freq[sandwich]==0)
                break;
            freq[sandwich]--;
        }
        return freq[0]+freq[1];        
    }
}