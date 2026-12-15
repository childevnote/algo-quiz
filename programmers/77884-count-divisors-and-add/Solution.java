class Solution {
    public int solution(int left, int right) {
        int answer = 0;
        for (int n = left; n <= right; n++) {
            int root = (int) Math.sqrt(n);
            if (root * root == n) {
                answer -= n;
            } else {
                answer += n;
            }
        }
        return answer;
    }
}
