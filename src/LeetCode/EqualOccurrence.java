package LeetCode;

public class EqualOccurrence   {
    static boolean areOccurrencesEqual(String s) {
        int[] freq = new int[26];
//        for(char ch: s.toCharArray()){
//            freq[ ch - 'a']++;
//        }
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }

        int count = freq[s.charAt(0)-'a'];

//        for(int i=0; i<s.length(); i++){
//           if( freq[s.charAt(i) - 'a'] != count ){
//               return false;
//           }
//        }

        for(char ch: s.toCharArray()){
            if(freq[ch-'a'] != count){
                return false;
            }
        }
        return true;
    }

    static void main() {

        String s="aaabb";
        System.out.println(areOccurrencesEqual(s) );
    }
}
