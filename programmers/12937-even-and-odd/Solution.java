class Solution {
    public String solution(int num) {
        // 1. num을 2로 나눈 나머지를 구한다.
        // 2. 나머지가 0이면 짝수이므로 "Even"을, 아니면 홀수이므로 "Odd"를 반환한다.
        // 0은 2로 나눈 나머지가 0이므로 짝수로 판정된다.
        return num % 2 == 0 ? "Even" : "Odd";
    }
}
