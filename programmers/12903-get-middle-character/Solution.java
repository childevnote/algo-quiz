class Solution {
    public String solution(String s) {
        int n = s.length();
        int mid = n / 2;
        if (n % 2 == 1) {
            return s.substring(mid, mid + 1);
        }
        return s.substring(mid - 1, mid + 1);
    }
}
