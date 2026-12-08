# https://school.programmers.co.kr/learn/courses/30/lessons/12935
# 2026-12-08

def solution(arr):
    # 1. 원소가 하나뿐이면 제거 후 빈 배열이 되므로 [-1] 반환
    if len(arr) == 1:
        return [-1]
    # 2. 가장 작은 값을 찾는다 (원소는 모두 서로 다름)
    smallest = min(arr)
    # 3. 가장 작은 값을 제외한 나머지를 원래 순서대로 반환
    return [x for x in arr if x != smallest]
