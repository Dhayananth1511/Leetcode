class Solution {
    public String decryptMessage(String s1) {

        String[] s2 = s1.split(" ");
        StringBuilder sb = new StringBuilder();

        for (String s : s2) {

            int i = s.indexOf('#');
            char[] ch = s.toCharArray();
            int num = 0;
            int n = s.length();

            for (int j = i + 1; j < n; j++) {
                num = num * 10 + (ch[j] - '0');
            }

            num = num % 26;

            for (int j = 0; j < i; j++) {

                char c = (char) (ch[j] - num);
                if (c < 'a') {
                    c = (char) (c + 26);
                }
                sb.append("" + (char) c);
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}