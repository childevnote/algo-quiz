class Solution {
    public int solution(int[] absolutes, boolean[] signs) {
        int sum = 0;

        // 1. 절댓값 배열을 인덱스 순서대로 순회한다.
        for (int i = 0; i < absolutes.length; i++) {
            // 2. 같은 인덱스의 부호가 참이면 더하고, 거짓이면 뺀다.
            if (signs[i]) {
                sum += absolutes[i];
            } else {
                sum -= absolutes[i];
            }
        }

        // 3. 누적한 합을 반환한다.
        return sum;
    }
}
