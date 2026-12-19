class Solution {
    public boolean solution(String s) {
        // ① 길이가 4 또는 6인지 먼저 확인한다
        if (s.length() != 4 && s.length() != 6) {
            return false;
        }
        // ② 모든 문자가 '0'~'9' 범위인지 확인한다
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}
