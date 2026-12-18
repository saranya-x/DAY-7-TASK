import java.util.Scanner;
public class Space{
    public static void main(String[]args){
        String str;
        String result="";
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  letters here:");
        str=sc.nextLine().trim();
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i)!= ' '|| (i > 0 && str.charAt(i - 1) != ' ')){
                 result = result + str.charAt(i);
            }
             
              }
            System.out.println(result);
}
}