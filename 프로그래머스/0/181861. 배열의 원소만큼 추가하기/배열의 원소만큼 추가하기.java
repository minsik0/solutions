class Solution {
    public int[] solution(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }

        int[] answer = new int[sum];
        int index = 0;

        for (int num : arr) {
            for (int i = 0; i < num; i++) {
                answer[index++] = num;
            }
        }
        return answer;
    }
}