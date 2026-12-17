class Solution {
    public String solution(String[] id_pw, String[][] db) {
        String id = id_pw[0];
        String pw = id_pw[1];

        for (String[] member : db) {
            if (member[0].equals(id)) {
                return member[1].equals(pw) ? "login" : "wrong pw";
            }
        }
        return "fail";
    }
}