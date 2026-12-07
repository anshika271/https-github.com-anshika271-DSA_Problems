class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix=strs[0];
        for(int i=1;i<strs.length;i++){
            String temp=strs[i];
            String res="";
            for(int j=0;j<prefix.length() && j<temp.length();j++){
                if(prefix.charAt(j)==temp.charAt(j)){
                    res=res+prefix.charAt(j);
                }
            else{
                break;
            }
            }
            // if(res.isEmpty()) return "";
             prefix=res;
              
           
            }
           
           return prefix;  
        }
       
    }

