class Solution {
    public List<String> letterCombinations(String digits) {
    String[] num = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    List<String>lt  = new ArrayList<>();
    if(digits.length() == 0) return lt;
    helper(0,new StringBuilder(),digits,lt,num);
    return lt;
    }
    static void helper(int i,StringBuilder sb,String input,List<String>lt, String[] num){
        if(i==input.length()){
            lt.add(sb.toString());
            return;
        }
        String key = num[input.charAt(i)-'0'];
        for(int j=0;j<key.length();j++){
            sb.append(key.charAt(j));
            helper(i+1,sb,input,lt,num);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}