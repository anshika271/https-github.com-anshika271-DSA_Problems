class Solution {
    public String resultingString(String s) {
      Stack<Character>st=new Stack<>();
      
      for(int i=0;i<s.length();i++){
         int a=s.charAt(i);
        
         if(!st.isEmpty() && 
         (Math.abs(a-st.peek())==1 || Math.abs(a-st.peek())==25)) {
            st.pop();
           
         }
         else{
              st.push(s.charAt(i));
         }
        
        

         
      }
    StringBuilder sb=new StringBuilder();
    for(char ch:st){
        sb.append(ch);
    }
    return sb.toString();
    }
}