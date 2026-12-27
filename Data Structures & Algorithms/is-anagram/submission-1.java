class Solution {
    public boolean isAnagram(String s, String t) {
      if (s.length() != t.length()) return false;
      char [] tarr = t.toCharArray();
      for(int i=0; i<s.length(); i++){
        char ch = s.charAt(i);
        boolean found = false;
        for(int j=i; j<t.length();j++){
             if(tarr[j]==ch){
                char temp = tarr[i];
                tarr[i]=tarr[j];
                tarr[j]= temp;
                found = true; 
                break;
             }
        }
        if(!found) return false;
      }
      return true;
    }
}
