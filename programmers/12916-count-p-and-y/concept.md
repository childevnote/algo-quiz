# 개념 정리

## 대소문자 통일

문자열을 비교하거나 셀 때 대소문자를 구분하지 않아야 한다면, 먼저 한쪽으로 통일하는 것이 간단하다.

```python
text = "AbC"
print(text.lower())  # "abc"
print(text.upper())  # "ABC"
```

Java에서는 문자 하나를 `Character.toLowerCase(c)`로 소문자로 바꿀 수 있다.

```java
char c = Character.toLowerCase('A');  // 'a'
```

## 문자 개수 세기

Python의 `str.count`는 부분 문자열이 몇 번 등장하는지 센다.

```python
print("banana".count("a"))  # 3
```

Java에서는 문자열을 순회하면서 원하는 문자일 때 카운터를 증가시키는 방식이 기본이다.

```java
int count = 0;
String text = "banana";
for (int i = 0; i < text.length(); i++) {
    if (text.charAt(i) == 'a') {
        count++;
    }
}
System.out.println(count);  // 3
```

## 카운터 비교

두 종류의 개수를 각각 세어 마지막에 비교하면, 둘 다 없는 경우도 0과 0의 비교로 자연스럽게 처리된다.
