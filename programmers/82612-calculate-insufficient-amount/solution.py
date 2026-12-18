# https://school.programmers.co.kr/learn/courses/30/lessons/82612
# 2026-12-18

def solution(price, money, count):
    # ① 총 이용료 = price * (1 + 2 + ... + count) = price * count * (count + 1) // 2
    total = price * count * (count + 1) // 2
    # ② 가진 금액보다 많으면 부족분, 아니면 0
    return max(total - money, 0)
