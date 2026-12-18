class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length()==0){
            return 0;
        }
        Set<Character> visited = new HashSet<>();

        int i = 0, j = 0;
        int res = Integer.MIN_VALUE;
        while( i<=j && j < s.length()){
            char c = s.charAt(j);
            if(!visited.contains(c)){
                visited.add(c);
                j++;
                res = Math.max(res, j-i);
            }
            else{
                while(visited.contains(c)){
                    visited.remove(s.charAt(i++));
                }
            }
        }
        
        return res;
    }
}
