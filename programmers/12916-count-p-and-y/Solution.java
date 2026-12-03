class Solution {
    boolean solution(String s) {
        int pCount = 0;
        int yCount = 0;

        // 1. 문자열을 한 글자씩 순회한다.
        for (int i = 0; i < s.length(); i++) {
            // 2. 대소문자 구분을 없애기 위해 소문자로 바꾼다.
            char c = Character.toLowerCase(s.charAt(i));
            // 3. p와 y인 경우에만 개수를 증가시킨다.
            if (c == 'p') {
                pCount++;
            } else if (c == 'y') {
                yCount++;
            }
        }

        // 4. 두 개수가 같으면 true, 다르면 false를 반환한다.
        return pCount == yCount;
    }
}
