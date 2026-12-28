class BrowserHistory {
    Deque<String> b=new ArrayDeque<>();
    Deque<String> f=new ArrayDeque<>();
    String cu;
    public BrowserHistory(String homepage) {
        cu=homepage;
    }
    
    public void visit(String url) {
        b.push(cu);
        cu=url;
        f.clear();
    }
    
    public String back(int s) {
        while(s>0 && !b.isEmpty())
        {
            f.push(cu);
            cu=b.pop();
            s--;
        }
        return cu;
    }

    
    public String forward(int s) {
        while(s>0 && !f.isEmpty())
        {
            b.push(cu);
            cu=f.pop();
            s--;
        }
        return cu;
        
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */