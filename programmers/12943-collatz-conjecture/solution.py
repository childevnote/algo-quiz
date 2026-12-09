# https://school.programmers.co.kr/learn/courses/30/lessons/12943
# 2026-12-09

def solution(num):
    # 1. 이미 1이면 반복 횟수는 0
    # 2. 짝수는 2로 나누고, 홀수는 3을 곱한 뒤 1을 더한다
    # 3. 최대 500번까지만 반복하고, 그 안에 1이 되지 않으면 -1
    count = 0
    while num != 1:
        if count == 500:
            return -1
        if num % 2 == 0:
            num //= 2
        else:
            num = num * 3 + 1
        count += 1
    return count
