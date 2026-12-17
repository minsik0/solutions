class Solution {
    public int solution(int chicken) {
        int answer = 0;
        
        for(int c = chicken; c >= 10; c = (c % 10) + (c / 10)) {
            answer += c / 10;
        }
        
        return answer;
    }
}