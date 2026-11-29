# 프로그래머스 12937 - 짝수와 홀수
# https://school.programmers.co.kr/learn/courses/30/lessons/12937
# 풀이 날짜: 2026-11-28

def solution(num):
    # 1. num을 2로 나눈 나머지를 구한다.
    # 2. 나머지가 0이면 짝수이므로 "Even"을, 1이면 홀수이므로 "Odd"를 반환한다.
    # 0은 2로 나눈 나머지가 0이므로 짝수로 판정된다.
    return "Even" if num % 2 == 0 else "Odd"
