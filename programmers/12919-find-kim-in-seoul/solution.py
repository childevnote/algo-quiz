# 프로그래머스 12919 서울에서 김서방 찾기
# https://school.programmers.co.kr/learn/courses/30/lessons/12919
# 2026-12-07


def solution(seoul):
    # 1. "Kim"이 있는 위치(인덱스)를 찾는다.
    x = seoul.index("Kim")
    # 2. 위치를 문장에 넣어 반환한다.
    return f"김서방은 {x}에 있다"
