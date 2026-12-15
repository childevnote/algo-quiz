# 개념 정리: 약수 쌍, 제곱수와 정수 제곱근

## 약수는 쌍으로 나타난다

자연수 `n`의 약수 `d`가 있으면 `n / d`도 약수이다. 예를 들어 36의 약수는 1과 36, 2와 18, 3과 12, 4와 9처럼 쌍을 이룬다. 그래서 약수의 개수는 기본적으로 짝수이다.

예외는 쌍의 두 수가 같은 경우, 즉 `d * d == n`인 제곱수이다. 36에서는 6이 자기 자신과 쌍을 이뤄 약수가 1, 2, 3, 4, 6, 9, 12, 18, 36으로 9개(홀수)가 된다. 반대로 제곱수가 아닌 수는 약수가 항상 짝수 개이다.

이 성질을 이용하면 약수를 전부 세지 않고도 개수의 홀짝을 알 수 있다.

```python
def has_odd_divisor_count(n):
    root = int(n ** 0.5)
    return root * root == n

print(has_odd_divisor_count(36))  # True
print(has_odd_divisor_count(35))  # False
```

## 정수 제곱근

정수 제곱근은 제곱근을 내림한 정수이다. Python 3.8 이상에서는 `math.isqrt`가 부동소수점 오차 없이 정확한 값을 반환한다.

```python
import math

print(math.isqrt(35))  # 5
print(math.isqrt(36))  # 6
print(math.isqrt(37))  # 6
```

Java에는 정수 제곱근 전용 함수가 없어 `Math.sqrt` 결과를 정수로 변환해 내림한 뒤, 제곱해 원래 수와 같은지 확인한다.

```java
int n = 49;
int root = (int) Math.sqrt(n);
boolean isSquare = root * root == n;
System.out.println(isSquare);  // true
```

큰 수에서는 부동소수점 제곱근이 실제 값보다 살짝 작거나 클 수 있으므로, 제곱해 비교하는 확인 단계가 판정을 안전하게 만든다. 더 엄격하게는 `root + 1`의 제곱이 `n` 이하인지도 함께 조정할 수 있다.

## 구간 순회와 부호 누적

연속된 정수 구간을 순회하며 조건에 따라 더하거나 빼는 패턴은 누적합의 변형이다.

```python
total = 0
for n in range(1, 11):
    if n % 2 == 0:
        total += n
    else:
        total -= n
print(total)  # 5
```

조건 판정이 상수 시간이라면 전체 시간 복잡도는 구간 길이에 비례하고, 추가 메모리는 누적 변수 하나로 충분하다.
