# 프로그래머스 12954 - x만큼 간격이 있는 n개의 숫자
# https://school.programmers.co.kr/learn/courses/30/lessons/12954
# 풀이 날짜: 2026-12-02

def solution(x, n):
    # 1. i가 1부터 n까지 변할 때 x * i가 원하는 수열의 각 항이다.
    # 2. 리스트 컴프리헨션으로 n개의 항을 한 번에 만든다.
    return [x * i for i in range(1, n + 1)]
