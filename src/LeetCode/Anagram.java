package LeetCode;

public class Anagram {
    //frequency counter for method 1
//    static int[] countFrequency(String str){
//        int[] freq = new int[26];
//        for(int i=0; i<str.length(); i++){
//            char ch = str.charAt(i);
//            int index = ch - 'a';
//            freq[index]++;
//        }
//
//        return freq;
//    }

    //method2-- using single freq array
    static boolean isAnagram(String a, String b){
        if(a.length() != b.length()){
            return false;
        }

        int[] freq = new int[26];
        for(int i=0; i<a.length(); i++){
            freq[a.charAt(i)- 'a']++;
            freq[b.charAt(i)- 'a']--;
        }
        for(int i=0; i<freq.length; i++){
            if(freq[i] != 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String str1="silent";
        String str2="listen";
        System.out.print(isAnagram(str1, str2));


        // method 1 code.
        // int[] freq1=countFrequency(str1);
        // int[] freq2=countFrequency(str2);
        // for(int i=0; i<str1.length(); i++){
        //     char ch = str1.charAt(i);
        //     int index = ch- 'a';
        //     if(freq1[index] != freq2[index]){
        //         System.out.print("False");
        //         return ;
        //     }

        // }
        // System.out.print("true");



    }
}
