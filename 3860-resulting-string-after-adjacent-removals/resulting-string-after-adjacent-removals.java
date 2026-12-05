class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
           char c = s.charAt(i);
           if(st.empty()){
            st.push(c);
            continue;
           }
           int dif = (c-'0') - (st.peek()-'0');
           if(dif ==1 || dif ==-1 || Math.abs(dif)==25){
            st.pop();
           }else {
            st.push(c);
           }
        }

        StringBuilder sb = new StringBuilder();
        for(char ch: st){
            sb.append(ch);
        }
        return sb.toString();
    }
}