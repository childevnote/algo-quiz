class Solution {
    public long[] solution(int x, int n) {
        // 1. x * n이 int 범위를 넘을 수 있어 결과 배열은 long[]으로 둔다.
        // 2. i번째(0-based) 항은 x * (i + 1)이다.
        long[] answer = new long[n];
        for (int i = 0; i < n; i++) {
            answer[i] = (long) x * (i + 1);
        }
        return answer;
    }
}
