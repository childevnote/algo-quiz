# https://school.programmers.co.kr/learn/courses/30/lessons/12917
# 2026-12-16

def solution(s):
    # ① 문자를 코드값 큰 순서로 정렬한다 (소문자 > 대문자)
    # ② 정렬된 문자들을 하나의 문자열로 합친다
    return "".join(sorted(s, reverse=True))
