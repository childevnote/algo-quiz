# 프로그래머스 77884 약수의 개수와 덧셈
# https://school.programmers.co.kr/learn/courses/30/lessons/77884
# 2026-12-15

import math

def solution(left, right):
    answer = 0
    for n in range(left, right + 1):
        root = math.isqrt(n)
        if root * root == n:
            answer -= n
        else:
            answer += n
    return answer
