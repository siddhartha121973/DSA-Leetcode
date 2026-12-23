class Solution {
    public boolean backspaceCompare(String s, String t) {
       Deque<Character>st = new ArrayDeque<>();
       Deque<Character>tt = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if( ch == '#'){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else{
                st.push(ch);
            }
        }

        StringBuilder str = new StringBuilder();
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        str.reverse();

        for(char ct :t.toCharArray()){
            if( ct == '#'){
                if(!tt.isEmpty()){
                    tt.pop();
                }
            }
            else{
                tt.push(ct);
            } 
        }  

        StringBuilder stt = new StringBuilder();
        while(!tt.isEmpty()){
            stt.append(tt.pop());
        }
        stt.reverse();

        if(str.toString().equals(stt.toString())){
            return true;
        }
        else{
            return false;
        }
    }
}