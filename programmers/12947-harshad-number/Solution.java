class Solution {
    public boolean solution(int x) {
        // 1. x의 각 자릿수를 더한다.
        // 2. 자릿수 합으로 x를 나눈 나머지가 0이면 하샤드 수이다.
        int digitSum = 0;
        int n = x;
        while (n > 0) {
            digitSum += n % 10;
            n /= 10;
        }
        return x % digitSum == 0;
    }
}
