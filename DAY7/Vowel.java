import java.util.Scanner;
public class Vowel{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter a string :");
        String str = sc.nextLine();
        int vowelCount = 0;
        int consonantCount = 0;
        for (int i = 0;i<str.length() ;i++){
            char ch = Character.toLowerCase(str.charAt(i));
             if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' ||ch == 'o' || ch == 'u') {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }
        System.out.println("Vowel Count: " + vowelCount);
        System.out.println("Consonant Count: " + consonantCount);
        }
    }