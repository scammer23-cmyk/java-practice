package LeetCode;
//leet code 409-- longest palindrome length.

public class LongestPalindrome {
    static void main() {
        String s= "Za";
        int[] freq = new int[128];
        int length =0;
        boolean hasOdd = false;
        for(char ch:s.toCharArray()){
            freq[ch]++;
        }
        for(int i=65; i<123; i++){

            if(freq[i] % 2 ==0){
                length += freq[i];
            }else{
                length += freq[i]-1;
                hasOdd= true;
            }
        }

        if(hasOdd){
            System.out.println("Length: "+ (length+1));
        }else{
            System.out.println(length);
        }
    }
}
