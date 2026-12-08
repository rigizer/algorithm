import java.util.*;

class Solution {
    Set<Integer> set = new HashSet<>();
    boolean[] prime;

    public int solution(String numbers) {
        boolean[] visited = new boolean[numbers.length()];
        dfs(numbers, "", visited);

        setPrime(Collections.max(set)); // 소수 연산

        int answer = 0;
        for (int num : set) {
            if (isPrime(num)) { // 소수 판별
                answer++;
            }
        }
        return answer;
    }

    // 순열 생성
    private void dfs(String numbers, String current, boolean[] visited) {
        if (!current.isEmpty()) {
            set.add(Integer.parseInt(current));
        }

        for (int i = 0; i < numbers.length(); i++) {
            if (visited[i]) continue;
            visited[i] = true;
            dfs(numbers, current + numbers.charAt(i), visited);
            visited[i] = false;
        }
    }

    // 에라토스테네스의 체
    private void setPrime(int max) {
        prime = new boolean[max + 1];
        Arrays.fill(prime, true);

        prime[0] = false;
        if (max >= 1) prime[1] = false;

        for (int i = 2; i * i <= max; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= max; j += i) {
                    prime[j] = false;
                }
            }
        }
    }

    // 소수 판별
    private boolean isPrime(int num) {
        return prime[num];
    }
}