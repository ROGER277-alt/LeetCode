class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n  = temp.length;
        Stack<Integer>st = new Stack<>();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temp[i]>temp[st.peek()]){
                int p = st.pop();
                arr[p] = i-p;
            }
            st.push(i);
        }
        return arr;
    }
}