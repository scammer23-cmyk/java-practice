package LeetCode; //2351

import java.util.Scanner;

public class FirstLetterToAppearTwice {
    static char repeatChar(String s) {
        int[] freq = new int[26];
        char ch = '\0';

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            if (freq[s.charAt(i) - 'a'] == 2) {
                ch = s.charAt(i);
                break;
            }

        }
        return ch;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String name= sc.next();
        sc.close();

        char ch = repeatChar(name);
        System.out.print(ch);
    }
}
