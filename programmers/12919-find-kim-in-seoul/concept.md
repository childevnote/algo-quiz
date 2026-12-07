# 개념 정리

## 선형 탐색

배열의 원소를 앞에서부터 하나씩 확인하며 목표 값을 찾는 방법이다. 정렬되지 않은 배열에서도 쓸 수 있고, 최악의 경우 배열 전체를 확인하므로 시간 복잡도는 O(n)이다. 목표를 찾으면 그 자리에서 탐색을 멈출 수 있다.

```python
values = [10, 20, 30]
for i, v in enumerate(values):
    if v == 20:
        print(i)  # 1
        break
```

## 리스트에서 값의 위치 찾기 (Python `index`)

Python 리스트의 `index` 메소드는 값이 처음 나타나는 위치를 반환한다. 값이 없으면 `ValueError`가 발생하므로, 존재가 보장될 때 쓰기 좋다.

```python
fruits = ["apple", "banana", "cherry"]
print(fruits.index("banana"))  # 1
```

## 문자열 비교 (Java `equals`)

Java에서 `==`는 두 참조가 같은 객체를 가리키는지 비교하고, `equals`는 문자열 내용이 같은지 비교한다. 문자열 내용 비교에는 `equals`를 쓴다.

```java
String a = new String("hello");
String b = new String("hello");
System.out.println(a == b);       // false
System.out.println(a.equals(b));  // true
```

## 문자열에 값 끼워 넣기

Python의 f-string은 중괄호 안에 변수나 식을 넣어 문자열로 만든다.

```python
count = 3
print(f"총 {count}개")  # 총 3개
```

Java에서는 `+` 연산자로 문자열과 다른 값을 이어 붙일 수 있고, 숫자는 자동으로 문자열로 변환된다.

```java
int count = 3;
System.out.println("총 " + count + "개");  // 총 3개
```
