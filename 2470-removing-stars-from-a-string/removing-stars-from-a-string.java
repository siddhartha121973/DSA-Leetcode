class Solution {
    public String removeStars(String s) {
        Deque<Character>st=new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch == '*'){
                if(!st.isEmpty()){
                    st.pop();
                }
                else{
                    continue;
                }
            }else{
                st.push(ch);
            }
        }
        StringBuilder str = new StringBuilder();
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        str.reverse();
        return str.toString();
        
    }
}