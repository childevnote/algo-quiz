class Solution {
    public String solution(String phone_number) {
        int len = phone_number.length();
        // ① 앞부분 길이만큼 '*' 반복
        // ② 뒤 4자리 잘라 이어 붙이기
        return "*".repeat(len - 4) + phone_number.substring(len - 4);
    }
}
