class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<s.length();i++){
            char curr = s.charAt(i);
            if(!st.isEmpty() && (Math.abs(st.peek() - curr) == 1 || Math.abs(st.peek() - curr) == 25)){
                st.pop();
            } else {
                st.push(curr);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch: st){
            sb.append(ch);
        }
        return sb.toString();
    }
}