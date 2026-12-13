class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder("");
        for(int i =0; i<s.length(); i++){
          if(i%2==1){
            int a = s.charAt(i) - '0';
            char c = (char)(s.charAt(i-1) + a);
            sb.append(c);
          }else {
            sb.append(s.charAt(i));
          }
     }
     return sb.toString();   
    }
}