class Solution {
    public String decodeMessage(String key, String message) {
        HashMap<Character,Character> map = new HashMap<>();
        
        char ch = 'a';

        for(int i=0; i<key.length(); i++){
            char c = key.charAt(i);
            if(c != ' ' && ! map.containsKey(c)){
                map.put(c, ch);
                ch++;
            }
        }
        String ans = "";

        for(int i=0; i<message.length(); i++){
            char c = message.charAt(i);
            if(c == ' '){
                ans += ' ';
            }else{
                ans += map.get(c);
            }
        }
        return ans;
    }
}