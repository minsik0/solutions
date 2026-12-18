class Solution {
    public String[] solution(String my_str, int n) {
        int str = my_str.length();
        int size = (str + n - 1) / n;
        String[] answer = new String[size];

        for (int i=0; i < size; i++) {
            int start = i * n;
            int end = Math.min(start + n, str);
            answer[i] = my_str.substring(start, end);
        }
        
        return answer;
    }
}