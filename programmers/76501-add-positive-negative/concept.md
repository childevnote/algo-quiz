# 개념 정리

## 두 배열을 짝지어 순회하기

길이가 같은 두 배열에서 같은 위치의 값을 함께 써야 할 때는 인덱스로 순회하거나, Python의 `zip`으로 짝지어 순회한다.

```python
names = ["a", "b", "c"]
scores = [10, 20, 30]
for name, score in zip(names, scores):
    print(name, score)
```

Java에서는 인덱스를 공유하는 반복문이 기본이다.

```java
String[] names = {"a", "b", "c"};
int[] scores = {10, 20, 30};
for (int i = 0; i < names.length; i++) {
    System.out.println(names[i] + " " + scores[i]);
}
```

## 조건에 따라 더하거나 빼기

불리언 값에 따라 부호를 바꿔 누적할 때는 조건 표현식이나 `if` 문으로 분기한다.

```python
total = 0
for value, plus in [(5, True), (3, False)]:
    total += value if plus else -value
print(total)  # 2
```

## 제너레이터와 sum

Python에서 `sum`에 제너레이터를 넘기면 중간 리스트를 만들지 않고 값을 하나씩 소비하며 합산한다.

```python
print(sum(x * 2 for x in range(5)))  # 20
```
