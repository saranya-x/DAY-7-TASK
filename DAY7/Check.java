import java.util.Scanner;
public class Check{
    public static void main(String[] args){
        String str;
        char ch;
        System.out.println("enter a word");
        Scanner sc = new Scanner (System.in);
        str = sc.nextLine();
        ch = sc.next().charAt(0);
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i)==ch){
                System.out.println("found");
            }else{
                System.out.println("not found");
            }


        }
    }
}