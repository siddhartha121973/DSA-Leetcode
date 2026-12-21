class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character>st=new ArrayDeque<>();
        for(char ch:num.toCharArray()){
            while(k!=0 && !st.isEmpty() && st.peek() > ch){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k!=0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.peek());
            st.pop();
        }
        ans.reverse(); 
        
        int i=0;
        while(i<ans.length() && ans.charAt(i)=='0'){
            i++;
        }
        String result = ans.substring(i);
        if(result.length() == 0){
            return "0";
        }
        else{
            return result;
        }
    }
}