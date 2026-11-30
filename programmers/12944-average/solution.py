# 프로그래머스 12944 - 평균 구하기
# https://school.programmers.co.kr/learn/courses/30/lessons/12944
# 풀이 날짜: 2026-11-30

def solution(arr):
    # 1. arr의 모든 원소를 합한다.
    # 2. 원소의 개수로 나누어 평균을 구한다.
    return sum(arr) / len(arr)
