package LeetCode;

public class RansomNote {
    //ransom note method
    static boolean isRansomNote(String a, String b){
        //a -- ransomNote , b -- magazine
        if(a.length() > b.length()){
            return false;
        }

        int[] freq = new int[26];
        for(int i=0; i<b.length(); i++){
            freq[b.charAt(i) - 'a']++;

        }

        for(int i=0; i<a.length(); i++){
            freq[a.charAt(i) - 'a']--;
            if(freq[a.charAt(i)-'a'] <0){
                return false;
            }

        }
        // if passes all conditions and all
        return true;
    }

    static void main() {

        System.out.print(isRansomNote("aapple", "abcppxylace"));
    }
}
