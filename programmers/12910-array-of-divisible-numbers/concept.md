# 개념 정리

## 나머지 연산과 나누어떨어짐

정수를 다른 정수로 나눈 나머지가 0이면 나누어떨어진다고 한다. Python과 Java 모두 `%` 연산자로 나머지를 구한다.

```python
print(10 % 5)  # 0
print(9 % 5)   # 4
```

```java
System.out.println(10 % 5);  // 0
System.out.println(9 % 5);   // 4
```

## 조건으로 원소 추리기 (필터링)

배열에서 조건을 만족하는 원소만 남기는 작업이다. Python에서는 리스트 컴프리헨션에 조건을 붙여 한 줄로 표현할 수 있다.

```python
values = [3, 8, 5, 12]
evens = [x for x in values if x % 2 == 0]
print(evens)  # [8, 12]
```

Java에서는 리스트에 조건을 만족하는 원소만 추가하는 방식이 기본이다.

```java
import java.util.ArrayList;
import java.util.List;

List<Integer> evens = new ArrayList<>();
for (int x : new int[]{3, 8, 5, 12}) {
    if (x % 2 == 0) {
        evens.add(x);
    }
}
```

## 오름차순 정렬

Python의 `sorted`는 정렬된 새 리스트를 반환하고 원본은 바꾸지 않는다.

```python
print(sorted([3, 1, 2]))  # [1, 2, 3]
```

Java에서는 `Collections.sort`가 리스트를 제자리에서 정렬한다.

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

List<Integer> values = new ArrayList<>(List.of(3, 1, 2));
Collections.sort(values);  // [1, 2, 3]
```

## 빈 결과 확인

필터링 결과가 비어 있는지는 Python에서는 리스트의 참/거짓으로, Java에서는 `isEmpty()`로 확인한다.

```python
result = []
if not result:
    print("비어 있음")
```

```java
if (evens.isEmpty()) {
    System.out.println("비어 있음");
}
```
