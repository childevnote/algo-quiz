# 프로그래머스 76501 음양 더하기
# https://school.programmers.co.kr/learn/courses/30/lessons/76501
# 2026-12-04


def solution(absolutes, signs):
    # 1. 절댓값과 부호를 같은 인덱스끼리 짝짓는다.
    # 2. 부호가 참이면 더하고, 거짓이면 뺀다.
    # 3. 누적한 합을 반환한다.
    return sum(value if sign else -value for value, sign in zip(absolutes, signs))
