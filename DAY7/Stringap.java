import java.util.Scanner;
public class Stringap{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a letter:");
        String n=sc.nextLine();
        int count=0;
        for(int i=0; i < n.length();i++){
            count++;
        }
        System.out.println("Count ="+count ); 
        sc.close(); 
    }
}