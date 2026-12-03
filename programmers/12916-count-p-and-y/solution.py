# 프로그래머스 12916 문자열 내 p와 y의 개수
# https://school.programmers.co.kr/learn/courses/30/lessons/12916
# 2026-12-03


def solution(s):
    # 1. 대소문자 구분을 없애기 위해 소문자로 통일한다.
    lowered = s.lower()
    # 2. p와 y의 개수를 각각 센다.
    # 3. 두 개수가 같으면 True, 다르면 False를 반환한다.
    return lowered.count("p") == lowered.count("y")
