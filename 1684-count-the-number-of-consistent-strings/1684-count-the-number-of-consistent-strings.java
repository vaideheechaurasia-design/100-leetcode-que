class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        char[] ch = allowed.toCharArray();
        int count = 0;
        for(int i=0 ; i<words.length; i++){
            boolean flag = true;

            for(int j=0; j<words[i].length(); j++){
                boolean found = false;
                for(int k=0; k<ch.length; k++){
                 if(ch[k] == words[i].charAt(j)){
                    found = true;
                    break;
                  }
                }
                if(flag != found){
                    flag = false;
                    break;
                }
            }
            if(flag == true){
                count++;
            }
        }
        return count;
    }
}