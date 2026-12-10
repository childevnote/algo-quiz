# 개념 정리: 문자열 슬라이싱과 문자열 반복

이 문제는 문자열의 일부 구간을 떼어 내고, 특정 문자를 정해진 횟수만큼 반복해 새 문자열을 만드는 개념으로 해결한다.

## 문자열 슬라이싱

문자열에서 연속된 구간을 떼어 내는 연산이다. 시작 위치와 끝 위치를 지정하면 해당 구간만으로 이루어진 새 문자열을 얻는다.

### Python 슬라이싱

Python에서는 `s[시작:끝]` 형태로 구간을 지정한다. 끝 위치는 포함되지 않는다. 음수 인덱스는 뒤에서부터 센 위치를 뜻한다. 끝을 생략하면 문자열 끝까지 가져온다.

```python
s = "abcdefgh"
s[2:5]    # "cde"
s[-3:]    # "fgh"  (뒤에서 3번째부터 끝까지)
s[:3]     # "abc"  (처음부터 3번째 앞까지)
```

### Java substring

Java에서는 `s.substring(시작)` 또는 `s.substring(시작, 끝)`을 쓴다. Python과 마찬가지로 끝 위치는 포함되지 않고, 끝을 생략하면 문자열 끝까지 가져온다.

```java
String s = "abcdefgh";
s.substring(2, 5);  // "cde"
s.substring(5);     // "fgh"
```

## 문자열 반복

같은 문자열을 여러 번 이어 붙인 새 문자열을 만드는 연산이다. 반복 횟수가 0이면 빈 문자열이 된다.

### Python

```python
"*" * 3    # "***"
"ab" * 2   # "abab"
"*" * 0    # ""
```

### Java

Java 11부터 `String.repeat(횟수)`를 제공한다.

```java
"*".repeat(3);  // "***"
"ab".repeat(2); // "abab"
"*".repeat(0);  // ""
```

## 문자열의 불변성

Python의 `str`와 Java의 `String`은 불변(immutable)이다. 한 번 만들어진 문자열의 내용을 바꿀 수 없고, 연결이나 슬라이싱 같은 연산은 항상 새 문자열을 만들어 낸다. 그래서 문자열을 조금씩 수정하는 연산은 매번 새 객체를 만들게 된다.

짧은 문자열을 몇 번 이어 붙이는 정도라면 이 비용은 무시할 수 있다. 다만 반복문 안에서 문자열을 계속 누적하면 매번 새 문자열이 생성되어 비용이 커지므로, 그럴 때는 Python의 `str.join`이나 Java의 `StringBuilder`를 쓰는 것이 좋다.

```python
# 반복문 안에서 문자열을 누적하는 대신 join을 쓴다
parts = ["a", "b", "c"]
"".join(parts)  # "abc"
```

```java
// 반복문 안에서 문자열을 누적하는 대신 StringBuilder를 쓴다
StringBuilder sb = new StringBuilder();
sb.append("a");
sb.append("b");
sb.append("c");
sb.toString();  // "abc"
```
