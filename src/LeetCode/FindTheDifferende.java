package LeetCode;

import java.util.Scanner;

//leet code: 389
public class FindTheDifferende {
    //method 2 (optimized approach)
    static char difference(String s, String t){
        int sum=0;
        for(char ch: s.toCharArray()){
            sum -=ch;
        }
        for(char ch: t.toCharArray()){
            sum += ch;
        }
        return (char)sum;
    }


    //method 1 (initial approach)
    static char diff(String s, String t){
        int[] freq = new int[26];
        char ch = '\0';
        for(int i=0; i<t.length(); i++){
            if(i<s.length())
                freq[s.charAt(i) - 'a']--;

            freq[t.charAt(i) - 'a']++;
        }
        for(int i =0; i<26; i++){
            if(freq[i] == 1){
                ch = (char)(i+'a');
            }
        }

        return ch;
    }


    static void main() {
        String s= "abc";
        String t="icab";

        System.out.print(difference(s,t));


    }
}
