class Solution {
    public int solution(int[] numbers) {
        // 1. 주어진 숫자들의 합을 구한다.
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }

        // 2. 0부터 9까지의 합 45에서 빼면 없는 숫자들의 합이 된다.
        return 45 - sum;
    }
}
