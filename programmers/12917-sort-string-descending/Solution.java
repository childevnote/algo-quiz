import java.util.Arrays;

class Solution {
    public String solution(String s) {
        // ① 문자열을 문자 배열로 바꾼다
        char[] chars = s.toCharArray();
        // ② 오름차순으로 정렬한다 (대문자 코드값이 소문자보다 작다)
        Arrays.sort(chars);
        // ③ 뒤집어 내림차순 문자열로 만든다
        return new StringBuilder(new String(chars)).reverse().toString();
    }
}
