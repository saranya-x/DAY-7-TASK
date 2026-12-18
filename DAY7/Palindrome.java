import java.util.Scanner;
public class Palindrome{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    String str,revString= "";
    System.out.print("enetr a string: ");
    str = sc.nextLine().toLowerCase();
    for(int i = str.length()-1;i>=0 ;i--){
        revString = revString+str.charAt(i);
    }
    if(str.equals(revString)){
       System.out.print("palindrome");
    }else{
       System.out.print("not a palindrome");
    }
}
}