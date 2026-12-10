import java.util.*;
class Solution {
    public List<String> solution(String my_string) {
        List<String> answer = new ArrayList<>();
        String word = "";
        for(int i = 0; i < my_string.length(); i++){
            char s = my_string.charAt(i);
            if(s>='a' && s<='z'){
                word+=s;
            }else if(word.length() > 0){
                answer.add(word);
                word = "";
            }
        }
        if (word.length() > 0) {
            answer.add(word);
        }
        return answer;
    }
}