package org.example;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any word : ");
        String word = sc.next();
        ReverseString reverseString = new ReverseString();
       String reverseWord = reverseString.reverse(word);
       System.out.println("This is your word in reverse order :"+reverseWord);

    }
}
