# 프로그래머스 12948 핸드폰 번호 가리기
# https://school.programmers.co.kr/learn/courses/30/lessons/12948
# 풀이 날짜: 2026-12-10

def solution(phone_number):
    # ① 앞부분 길이만큼 '*' 반복
    # ② 뒤 4자리 슬라이싱 후 이어 붙이기
    return "*" * (len(phone_number) - 4) + phone_number[-4:]
