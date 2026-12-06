import java.util.*;
class Solution {
    public int solution(int storey) {
        int answer = 0;
        String number = String.valueOf(storey);
        String[] num = new String[number.length()];
        for(int i = 0; i < num.length; i++){
            num[i] = String.valueOf(number.charAt(num.length - i - 1));
        }
        for(int i = 0; i < num.length-1; i++){
            int ns = Integer.parseInt(num[i]);
            if(ns > 5){
                answer+=(10-ns);
                num[i+1] = String.valueOf(Integer.parseInt(num[i+1])+1);
            }else if(ns == 5){
                answer+=5;
                if(Integer.parseInt(num[i+1]) >= 5){
                    num[i+1] = String.valueOf(Integer.parseInt(num[i+1])+1);
                }
            }
            else{
                answer+=ns;
            }
        }
        int last = Integer.parseInt(num[num.length-1]);
        if(last > 5){
            answer+=(10-last)+1;
        }else{
            answer+=last;
        }
        return answer;
    }
}