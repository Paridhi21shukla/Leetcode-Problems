class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] ans = new int[n];
        int[] stack = new int[logs.size()];
        int top = -1;
        int prev = 0;

        for (String log : logs) {
            int first = log.indexOf(':');
            int second = log.indexOf(':', first + 1);

            int id = Integer.parseInt(log.substring(0, first));
            int time = Integer.parseInt(log.substring(second + 1));

            if (log.charAt(first + 1) == 's') {
                if (top != -1) {
                    ans[stack[top]] += time - prev;
                }

                stack[++top] = id;
                prev = time;
            } else {
                ans[stack[top]] += time - prev + 1;
                top--;
                prev = time + 1;
            }
        }

        return ans;
    }
}