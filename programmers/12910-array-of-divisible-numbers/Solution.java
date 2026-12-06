import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int[] solution(int[] arr, int divisor) {
        // 1. divisor로 나누어 떨어지는 원소만 모은다.
        List<Integer> list = new ArrayList<>();
        for (int x : arr) {
            if (x % divisor == 0) {
                list.add(x);
            }
        }

        // 2. 남은 원소가 없으면 [-1]을 반환한다.
        if (list.isEmpty()) {
            return new int[]{-1};
        }

        // 3. 오름차순으로 정렬해 배열로 변환한다.
        Collections.sort(list);
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}
