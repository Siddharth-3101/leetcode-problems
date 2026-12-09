class TreeAncestor {
    int[][] up;
    int a;
    public TreeAncestor(int n, int[] parent) {
        a=1;
        while((1<<a)<=n){
            a++;
        }
        up=new int[n][a];
        for(int i=0;i<n;i++){
            up[i][0]=parent[i];
        }
        for(int j=1;j<a;j++){
            for(int i=0;i<n;i++){
                int mid=up[i][j-1];
                if(mid==-1){
                    up[i][j]=-1;
                }
                else{
                    up[i][j]=up[mid][j-1];
                }
            }
        }
    }
    
    public int getKthAncestor(int node, int k) {
        int j=0;
        while(k>0 && node!=-1){
            if((k&1)==1){
                node=up[node][j];
            }
            j++;
            k>>=1;
        }
        return node;
    }
}

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * TreeAncestor obj = new TreeAncestor(n, parent);
 * int param_1 = obj.getKthAncestor(node,k);
 */