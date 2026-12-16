# 개념 정리

## 문자 코드값 (ASCII / Unicode 코드 포인트)

컴퓨터는 문자를 숫자로 저장한다. 영문 대문자는 65(`A`)~90(`Z`), 소문자는 97(`a`)~122(`z`)이다. 그래서 코드값으로 비교하면 모든 대문자가 모든 소문자보다 작고, 같은 대소문자 안에서는 알파벳 뒤쪽이 더 크다.

```python
ord("A"), ord("Z"), ord("a"), ord("z")  # 65, 90, 97, 122
"A" < "a"  # True
```

```java
System.out.println((int) 'A'); // 65
System.out.println((int) 'a'); // 97
```

## 문자열을 문자 단위로 정렬하기

문자열 자체는 정렬할 수 없으므로 문자들의 모음으로 바꾼 뒤 정렬하고 다시 합친다.

Python에서는 `sorted`가 문자 리스트를 반환하고, `reverse=True`를 주면 내림차순이 된다.

```python
chars = sorted("cba", reverse=True)  # ['c', 'b', 'a']
"".join(chars)  # "cba"
```

Java에서는 `toCharArray()`로 `char[]`를 만들고 `Arrays.sort`로 오름차순 정렬한다. 내림차순이 필요하면 정렬 결과를 뒤집는다.

```java
char[] chars = "cba".toCharArray();
java.util.Arrays.sort(chars);                 // ['a', 'b', 'c']
String desc = new StringBuilder(new String(chars)).reverse().toString(); // "cba"
```

정렬의 시간 복잡도는 문자 수 n에 대해 O(n log n)이고, 문자 배열과 결과 문자열 때문에 공간은 O(n)이다.
