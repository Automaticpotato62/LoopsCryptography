package LoopsCryptography;
import java.util.Scanner;
public class Crypto {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the encryption message ");
        String result = input.nextLine();
        int[] encriptionKey = new int[26];
        for(int i = 0; i < encriptionKey.length; i++){
             for(int value : encriptionKey){
                   result += encriptionKey[i];
             }
        }
        
    }
}
