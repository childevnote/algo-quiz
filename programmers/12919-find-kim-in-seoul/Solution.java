class Solution {
    public String solution(String[] seoul) {
        // 1. 배열을 앞에서부터 살펴 "Kim"이 있는 위치를 찾는다.
        for (int i = 0; i < seoul.length; i++) {
            if (seoul[i].equals("Kim")) {
                // 2. 위치를 문장에 넣어 반환한다.
                return "김서방은 " + i + "에 있다";
            }
        }
        // 문제 조건상 "Kim"은 반드시 있으므로 여기까지 오지 않는다.
        return "";
    }
}
