class Solution {
    public int firstUniqChar(String s) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            // If character appears for the first time,
            // add its index to the queue
            if(!map.containsKey(ch)){   
                q.add(i);
            }

            // Update the frequency of the current character
            map.put(ch,map.getOrDefault(ch, 0) + 1);

            while(!q.isEmpty()){

                // Check frequency of the character at the front index
                if(map.get(s.charAt(q.peek())) > 1){
                    q.remove();
                }
                // Front character is unique, so stop removing
                else{
                    break;
                }
            }
        }
        // If queue is empty, no unique character exists
        if(q.isEmpty()){
            return -1;
        }

        // Return the index of the first unique character
        else{
            return q.peek();
        }
    }
}