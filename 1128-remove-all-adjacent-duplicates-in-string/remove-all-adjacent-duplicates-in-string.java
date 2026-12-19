class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st= new Stack<>();

        char[] arr = s.toCharArray();

        StringBuilder ans= new StringBuilder();

        for(int i=0; i<arr.length; i++){
            if(st.isEmpty() || st.peek()!=arr[i]){
                st.push(arr[i]);
            }
            else{
                st.pop();
            }
        }

        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();

    }
}