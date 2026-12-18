import java.util.Scanner;
public class Last{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int  position=str.lastIndexOf(" ");
        String r=str.substring(0, position);
        System.out.println(r);
    }
}
