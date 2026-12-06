# 프로그래머스 12910 나누어 떨어지는 숫자 배열
# https://school.programmers.co.kr/learn/courses/30/lessons/12910
# 2026-12-06


def solution(arr, divisor):
    # 1. divisor로 나누어 떨어지는 원소만 남긴다.
    answer = [x for x in arr if x % divisor == 0]
    # 2. 남은 원소가 없으면 [-1]을 반환한다.
    if not answer:
        return [-1]
    # 3. 오름차순으로 정렬해 반환한다.
    return sorted(answer)
