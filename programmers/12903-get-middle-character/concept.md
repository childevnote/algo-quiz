# 개념 정리

## 정수 나눗셈

정수끼리 나누면 소수점 이하를 버린 몫만 남는다. Python에서는 `//` 연산자, Java에서는 정수끼리의 `/` 연산이 이에 해당한다.

```python
7 // 2   # 3
8 // 2   # 4
```

```java
int a = 7 / 2;  // 3
int b = 8 / 2;  // 4
```

길이 `n`인 배열이나 문자열의 가운데 인덱스를 구할 때 자주 쓴다. `n // 2`는 홀수 길이에서는 정확한 가운데, 짝수 길이에서는 가운데 두 원소 중 오른쪽 원소의 인덱스가 된다.

## 나머지로 홀수·짝수 판정하기

2로 나눈 나머지가 1이면 홀수, 0이면 짝수이다.

```python
def is_odd(n):
    return n % 2 == 1
```

```java
boolean isOdd(int n) {
    return n % 2 == 1;
}
```

## 부분 문자열 꺼내기

Python의 슬라이싱 `s[start:end]`는 `start` 인덱스부터 `end` 인덱스 직전까지를 가져온다. 끝 인덱스는 포함되지 않는다.

```python
word = "hello"
word[1:3]  # "el"
word[2]    # "l"
```

Java의 `substring(start, end)`도 같은 규칙이다.

```java
String word = "hello";
word.substring(1, 3);  // "el"
word.substring(2, 3);  // "l"
```

한 글자만 가져오려면 시작과 끝의 차이가 1이 되도록 지정한다.
