class BrowserHistory {
    Deque<String>currHis = new ArrayDeque<>();
    Deque<String>forwardHis = new ArrayDeque<>();

    public BrowserHistory(String homepage) {
        currHis = new ArrayDeque<>();
        forwardHis = new ArrayDeque<>();

        currHis.push(homepage);
    }
    
    public void visit(String url) {
        currHis.push(url);
        //while(!forwardHis.isEmpty()){
        //    forwardHis.pop();
        //}
        forwardHis = new ArrayDeque<>();
        
    }
    
    public String back(int steps) {
        while(steps>0){
            if(currHis.size()>1){
                forwardHis.push(currHis.pop());
            }
            else{
                break;
            }
            steps--;
        }
        return currHis.peek();
    }
    
    public String forward(int steps) {
        while(steps>0){
            if(forwardHis.size()>0){
                currHis.push(forwardHis.pop());
            }
            else{
                break;
            }
            steps--;
        }
        return currHis.peek();
        
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */