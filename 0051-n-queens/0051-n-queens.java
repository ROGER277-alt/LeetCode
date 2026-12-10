class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] b = new char[n][n];
        List<List<String>> st = new ArrayList<>();
        for(int i=0;i<n;i++)Arrays.fill(b[i],'.');
        solve(b,0,n,st);
        return st;
    }
    public void solve(char[][] b,int r,int n,List<List<String>>st){
        if(r==n){
            List<String>temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(b[i]));
            }
            st.add(temp);
        }
        for(int i=0;i<n;i++){
            if(issafe(b,r,i,n)){
                b[r][i]='Q';
                solve(b,r+1,n,st);
                b[r][i]='.';
            }
        }
    }
    public boolean issafe(char[][] b,int r,int c,int n){
        for(int i=0;i<n;i++){
            if(b[i][c]=='Q')return false;
        }
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--){
            if(b[i][j]=='Q')return false;
        }
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++){
            if(b[i][j]=='Q')return false;
        }
        return true;
    } 
}