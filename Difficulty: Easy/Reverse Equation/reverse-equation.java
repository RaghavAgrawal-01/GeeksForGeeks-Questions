class Solution {
    String reverseEqn(String s) {
        int n = s.length();
        ArrayList<String> tokens = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                if(num.length() > 0) {
                    tokens.add(num.toString());
                    num.setLength(0);
                }
                tokens.add(String.valueOf(ch));
            }
            else {
                num.append(ch);
            }
        }

        if(num.length() > 0) {
            tokens.add(num.toString());
        }

        StringBuilder ans = new StringBuilder(n);
        for(int i = tokens.size() - 1; i >= 0; i--) {
            ans.append(tokens.get(i));
        }

        return ans.toString();
    }
}