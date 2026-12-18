class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            boolean can = true;
            while (!st.isEmpty() && st.peek() > 0 && asteroids[i] < 0) {
                if (st.peek() > Math.abs(asteroids[i])) {
                    can = false;
                    break;
                } else if (st.peek() < Math.abs(asteroids[i])) {
                    st.pop();
                } else {
                    can = false;
                    st.pop();
                    break;
                }
            }
            if (can) {
                st.add(asteroids[i]);
            }
        }
        List<Integer> list = new ArrayList<>();
        while (!st.isEmpty()) {
            list.add(st.peek());
            st.pop();
        }
        Collections.reverse(list);
        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}