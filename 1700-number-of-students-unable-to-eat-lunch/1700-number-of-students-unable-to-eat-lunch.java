class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        // Count students who prefer 0 and 1
        int oneCount = 0;
        int zeroCount = 0;

        for(int student : students){
            if(student == 1){
                oneCount++;
            }
            else{
                zeroCount++;
            }
        }

         // Process sandwiches in their given order
        for(int sandwich : sandwiches){

            // If nobody prefers sandwich 0,
            // all remaining students prefer sandwich 1
            if(sandwich == 0 && zeroCount == 0){
                return oneCount;
            }

            // If nobody prefers sandwich 1,
            // all remaining students prefer sandwich 0
            if(sandwich == 1 && oneCount == 0){
                return zeroCount;
            }

            // Decrease the count of students served
            if(sandwich == 0){
                zeroCount--;
            }
            else{
                oneCount--;
            }
        }

        // All students successfully received sandwiches
        return 0;
    }
}