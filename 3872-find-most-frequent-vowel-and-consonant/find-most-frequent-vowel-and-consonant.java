// class Solution {
//     public int maxFreqSum(String s) {
//         Map<Character,Integer> mp=new HashMap<>();
//         int vc=0,vf=0;
//         for(int i=0;i<s.length();i++)
//         {
//             mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
//         }
//         for(int i=0;i<s.length();i++)
//         {
//             if("aeiou".contains(s.charAt(i)+""))
//             {
//                 if(vf<mp.get(s.charAt(i)))
//                 {
//                     vf=mp.get(s.charAt(i));
//                 }
//             }
//             else
//             {
//                 if(vc<mp.get(s.charAt(i)))
//                 {
//                     vc=mp.get(s.charAt(i));
//                 }
//             }
//         }
//         return vc+vf;
//     }
// }
class Solution {
    public int maxFreqSum(String s) {
        
        int[] freq = new int[26];
        int vmax = 0, cmax = 0;

        for(char ch : s.toCharArray()){

            freq[ch - 'a']++;

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
                vmax = Math.max(vmax, freq[ch - 'a']);
            }
            else{
                cmax = Math.max(cmax, freq[ch - 'a']);
            }
        }

        return vmax + cmax;
    }
}