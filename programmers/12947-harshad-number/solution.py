# 프로그래머스 12947 - 하샤드 수
# https://school.programmers.co.kr/learn/courses/30/lessons/12947
# 풀이 날짜: 2026-12-01

def solution(x):
    # 1. x의 각 자릿수를 더한다.
    # 2. 자릿수 합으로 x를 나눈 나머지가 0이면 하샤드 수이다.
    digit_sum = 0
    n = x
    while n > 0:
        digit_sum += n % 10
        n //= 10
    return x % digit_sum == 0
