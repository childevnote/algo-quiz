class Solution {
    public int solution(int num) {
        // 1. 중간값이 int 범위를 넘을 수 있어 long으로 계산한다
        long n = num;
        // 2. 짝수는 2로 나누고, 홀수는 3을 곱한 뒤 1을 더한다
        // 3. 최대 500번까지만 반복하고, 그 안에 1이 되지 않으면 -1
        int count = 0;
        while (n != 1) {
            if (count == 500) {
                return -1;
            }
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = n * 3 + 1;
            }
            count++;
        }
        return count;
    }
}
