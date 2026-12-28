package LeetCode;

public class Pangram {

    //method 2 -- optimizied
    static boolean checkIfPangram(String sentence){
        boolean[] arr = new boolean[26];
        int count=0;
        for(char ch: sentence.toCharArray()){
            if( !arr[ch - 'a']){
                arr[ch - 'a']= true;
                count++;
            }
        }
        return (count == 26);
    }

    //method 1 -- initial approach
    static boolean checkPangram(String sentence){
        int[] freq = new int[26];
        for(int i=0; i<sentence.length(); i++){
            freq[sentence.charAt(i) - 'a']++;
        }
        for(int i=0; i<26; i++){
            if(freq[i] ==0){
                return false;
            }
        }

        return true;
    }

    static void main() {
        String sentence = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println(checkIfPangram(sentence));
        System.out.println(checkPangram(sentence));

    }
}
