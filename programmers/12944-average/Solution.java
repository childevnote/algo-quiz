class Solution {
    public double solution(int[] arr) {
        // 1. arr의 모든 원소를 합한다.
        // 2. 원소의 개수로 나누어 평균을 구한다.
        double sum = 0;
        for (int n : arr) {
            sum += n;
        }
        return sum / arr.length;
    }
}
