# 프로그래머스 70128 내적
# https://school.programmers.co.kr/learn/courses/30/lessons/70128
# 2026-12-11

def solution(a, b):
    return sum(x * y for x, y in zip(a, b))
