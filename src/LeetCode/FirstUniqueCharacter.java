package LeetCode; //387

import java.util.Scanner;

public class FirstUniqueCharacter {
    static int firstUnique(String s){
        int[] freq = new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }
        for(int i=0; i<s.length(); i++){

            if(freq[s.charAt(i)-'a'] == 1){
                return i;
            }
        }
        return -1;
     }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s= sc.next();
        sc.close();

        System.out.print(firstUnique(s));
    }
}

