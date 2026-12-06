# 나누어 떨어지는 숫자 배열

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/12910
- 레벨: Lv.1
- 카테고리: 연습문제

## 문제 핵심 요약

자연수 배열과 자연수 divisor가 주어진다. divisor로 나누어떨어지는 원소만 골라 오름차순으로 정렬한 배열을 반환한다. 그런 원소가 하나도 없으면 -1만 담은 배열을 반환한다. 배열 원소는 서로 다르고 길이는 1 이상이다.

입출력 예:

| arr | divisor | return |
|---|---|---|
| `[5, 9, 7, 10]` | `5` | `[5, 10]` |
| `[2, 36, 1, 3]` | `1` | `[1, 2, 3, 36]` |
| `[3, 2, 6]` | `10` | `[-1]` |

## 문제 분석 및 핵심 로직

해야 할 일은 세 단계로 나뉜다. 나머지가 0인 원소만 남기는 필터링, 결과가 비었는지 확인하는 예외 처리, 오름차순 정렬이다. 순서를 바꾸어 먼저 정렬한 뒤 필터링해도 결과는 같지만, 필터링을 먼저 하면 정렬 대상이 줄어든다.

## 개념별 심층 설명

### 초심자 방식: 정렬 후 하나씩 확인

배열 전체를 먼저 정렬하고 각 원소가 나누어떨어지는지 확인해 새 배열에 담는 방식이다. 동작은 하지만 버려질 원소까지 정렬하므로 정렬 비용이 커진다. 또한 빈 결과일 때 -1을 넣는 처리를 빠뜨리기 쉽다.

### 개선 방식: 필터링 후 정렬

나머지 연산으로 나누어떨어지는 원소만 먼저 추리면 정렬 대상이 결과 크기만큼으로 줄어든다. Python에서는 리스트 컴프리헨션으로 한 번에 추리고 `sorted`로 정렬한다. Java에서는 `ArrayList`에 모은 뒤 `Collections.sort`로 정렬하고 배열로 변환한다. 두 언어 모두 빈 결과인 경우를 정렬 전에 확인해 `[-1]`을 반환한다.

## 학습 노트

- 막혔던 점: 없음. 빈 결과일 때 `[-1]`을 반환하는 예외 처리가 유일한 주의점이다.
- 핵심 포인트: 나머지가 0인 원소만 남기고, 비었으면 `[-1]`, 아니면 오름차순 정렬한다.
- 개선: 정렬보다 필터링을 먼저 해 정렬 대상을 줄였다.

## 최종 솔루션 코드

### Python

```python
def solution(arr, divisor):
    # 1. divisor로 나누어 떨어지는 원소만 남긴다.
    answer = [x for x in arr if x % divisor == 0]
    # 2. 남은 원소가 없으면 [-1]을 반환한다.
    if not answer:
        return [-1]
    # 3. 오름차순으로 정렬해 반환한다.
    return sorted(answer)
```

### Java

```java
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
```

## 성능 측정

로컬 실측 (예제 케이스는 반복 실행 평균, n=100,000은 무작위 자연수 배열에 divisor=7 적용).

| 구분 | Python | Java |
|---|---|---|
| 예제 케이스 (`[5, 9, 7, 10]`, divisor=5) | 약 0.000520 ms/회 | 약 0.000392 ms/회 |
| n=100,000 무작위 배열 | 약 6.8862 ms/회, 피크 메모리 약 407,280 bytes | 약 4.4228 ms/회, GC 후 메모리 변화 -467,016 bytes (측정 노이즈 범위) |

- 시간 복잡도: O(n + k log k) — n은 배열 길이, k는 나누어떨어지는 원소 수. 필터링이 O(n), 정렬이 O(k log k)이다.
- 공간 복잡도: O(k) — 결과 원소를 담는 공간이 필요하다.

## 요약

나머지가 0인 원소만 추리고, 비었으면 `[-1]`을, 아니면 오름차순으로 정렬해 반환한다.
