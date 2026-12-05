# 프로그래머스 86051 없는 숫자 더하기
# https://school.programmers.co.kr/learn/courses/30/lessons/86051
# 2026-12-05


def solution(numbers):
    # 1. 0부터 9까지의 합은 45이다.
    # 2. 주어진 숫자들의 합을 빼면 없는 숫자들의 합이 된다.
    return 45 - sum(numbers)
