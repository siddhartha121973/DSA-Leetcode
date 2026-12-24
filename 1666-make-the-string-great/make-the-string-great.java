class Solution {
    public String makeGood(String s) {
       StringBuilder str = new StringBuilder();
       for(char ch : s.toCharArray()){
        int n = str.length();
        if(n>0 && Math.abs(str.charAt(n-1) - ch) == 32){
            str.deleteCharAt(n-1);
        }
        else{
            str.append(ch);
        }
       } 
       return str.toString();
    }
}