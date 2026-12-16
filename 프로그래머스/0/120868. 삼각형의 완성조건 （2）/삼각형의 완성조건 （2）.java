class Solution {
    public int solution(int[] sides) {
        int minSide = Math.min(sides[0], sides[1]);
        
        return minSide * 2 - 1;
    }
}