# 개념 정리

## 문자열 길이 확인

문자열의 길이는 Python에서 `len(s)`, Java에서 `s.length()`로 구한다. 허용 길이가 몇 개로 정해져 있으면 집합 포함 여부나 동등 비교의 결합으로 표현한다.

```python
len("abcd") in (2, 4)   # True
```

```java
String s = "abcd";
boolean ok = s.length() == 2 || s.length() == 4;
```

## 숫자 문자 판정

문자가 ASCII 숫자 `'0'`~`'9'`인지는 코드값 범위 비교로 판정할 수 있다. 숫자는 코드표에서 연속 구간을 차지하므로 범위 비교 하나로 충분하다.

```java
char c = '7';
boolean isDigit = c >= '0' && c <= '9';  // true
```

Python의 `str.isdigit()`는 문자열 전체가 숫자 문자로만 이루어졌는지 판정한다. 빈 문자열은 거짓이며, 유니코드 숫자 문자도 참이 될 수 있어 ASCII 숫자만 허용해야 하는 상황에서는 주의가 필요하다.

```python
"123".isdigit()   # True
"12a".isdigit()   # False
"".isdigit()      # False
```

Java의 `Character.isDigit()` 역시 유니코드 숫자를 포함한다. ASCII 범위만 허용하려면 위의 범위 비교를 쓴다.

## 단락 평가 (short-circuit evaluation)

`and`/`&&`는 앞 조건이 거짓이면 뒤 조건을 평가하지 않고, `or`/`||`는 앞 조건이 참이면 뒤를 평가하지 않는다. 저렴하거나 탈락률이 높은 검사를 앞에 두면 불필요한 연산을 아낄 수 있다.

```python
def check(s):
    return len(s) == 4 and s.isdigit()  # 길이가 다르면 isdigit()를 호출하지 않음
```
