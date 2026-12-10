class Solution {
    public List<List<Integer>> combinationSum(int[] c, int target) {
        List<List<Integer>> st=new ArrayList<>();
        help(c,target,0,st,new ArrayList<>());
        return st;
    }
    public void help(int[] c,int t,int i,List<List<Integer>>st,List<Integer>curr){
        if(t==0){
            st.add(new ArrayList<>(curr));
            return;
        }
        if(i==c.length || t<0)return;
        curr.add(c[i]);
        help(c,t-c[i],i,st,curr);
        curr.remove(curr.size()-1);
        help(c,t,i+1,st,curr);
    }
}