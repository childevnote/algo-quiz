# https://school.programmers.co.kr/learn/courses/30/lessons/12918
# 2026-12-19

def solution(s):
    # ① 길이가 4 또는 6인지 먼저 확인한다
    # ② 모든 문자가 숫자인지 확인한다
    return len(s) in (4, 6) and s.isdigit()
