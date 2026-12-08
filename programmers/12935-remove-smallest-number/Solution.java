class Solution {
    public int[] solution(int[] arr) {
        // 1. 원소가 하나뿐이면 제거 후 빈 배열이 되므로 [-1] 반환
        if (arr.length == 1) {
            return new int[]{-1};
        }
        // 2. 가장 작은 값을 찾는다 (원소는 모두 서로 다름)
        int smallest = arr[0];
        for (int x : arr) {
            if (x < smallest) {
                smallest = x;
            }
        }
        // 3. 가장 작은 값을 제외한 나머지를 원래 순서대로 채운다
        int[] answer = new int[arr.length - 1];
        int idx = 0;
        for (int x : arr) {
            if (x != smallest) {
                answer[idx++] = x;
            }
        }
        return answer;
    }
}
