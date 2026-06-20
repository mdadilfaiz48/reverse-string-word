package org.example;

public class ReverseString {
    public String reverse(String word){
        String rev = "";
        for(int i = word.length()-1; i>=0; i--){
             rev = rev + word.charAt(i);
        }
         return rev;
    }
}
