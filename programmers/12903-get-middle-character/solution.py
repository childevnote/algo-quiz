# 프로그래머스 12903 가운데 글자 가져오기
# https://school.programmers.co.kr/learn/courses/30/lessons/12903
# 2026-12-12

def solution(s):
    n = len(s)
    mid = n // 2
    if n % 2 == 1:
        return s[mid]
    return s[mid - 1:mid + 1]
