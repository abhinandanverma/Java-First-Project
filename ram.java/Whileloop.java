import java.util.Scanner;
//print 1 to n
public class Whileloop{
    public static void main(String[]args){
    Scanner sc =new Scanner (System.in);
    System.out.println("enter a number:");
    int n=sc.nextInt();
    int num=1;
    while(num<=n){
        System.out.println(num);
        num=num+1;

    }
}
}