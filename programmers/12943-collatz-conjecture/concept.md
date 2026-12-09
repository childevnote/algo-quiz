# 개념 정리

## 상태 전이 반복 (while 루프와 종료 조건)

현재 상태만으로 다음 상태가 정해지는 과정은 반복문으로 표현한다. 이때 종료 조건을 빠짐없이 두는 것이 중요하다. 목표 상태에 도달했을 때의 종료와, 너무 오래 걸릴 때 끊는 상한 종료를 함께 두면 무한 루프를 막을 수 있다.

```python
state = start
steps = 0
while state != goal:
    if steps == limit:
        break
    state = transition(state)
    steps += 1
```

## 짝·홀 판정

정수를 2로 나눈 나머지로 짝·홀을 구분한다. Python에서는 `n % 2 == 0`, Java에서도 같은 식을 쓴다. 비트 연산 `n & 1`로 마지막 비트를 보는 방법도 있다.

```python
if n % 2 == 0:
    print("짝수")
else:
    print("홀수")
```

## 정수 오버플로와 넓은 타입

반복 과정에서 값이 커지는 계산은 입력 범위만 보고 타입을 정하면 안 된다. Java의 `int`는 약 21억까지만 표현하므로, 중간값이 이를 넘을 가능성이 있으면 `long`으로 옮겨 계산한다. Python 정수는 임의 정밀도라 이런 제한이 없다.

```java
long value = input;  // 이후 계산은 long으로 수행
value = value * 3 + 1;
```
