class Solution {
    public String thousandSeparator(int n) {
        StringBuilder sb = new StringBuilder();
        String s =  "" + n;
        char[] ch = s.toCharArray();
        int c = 1;
        for(int i = ch.length - 1; i >= 0; i--){
            sb.append("" + ch[i]);
            if(c % 3 == 0 && i != 0){
                sb.append(".");
            }
            c++;
        }
        return sb.reverse().toString();
    }
}