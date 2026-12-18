class Solution {
    public long solution(int price, int money, int count) {
        // ① 총 이용료 = price * (1 + 2 + ... + count), long으로 계산해 오버플로를 피한다
        long total = (long) price * count * (count + 1) / 2;
        // ② 가진 금액보다 많으면 부족분, 아니면 0
        return Math.max(total - money, 0);
    }
}
