import java.util.Scanner;
//print 1 to n natural number sum
public class Forloopsum{
    public static void main(String[]args){
    Scanner sc =new Scanner(System.in);
    System.out.println("enter a number:");
    int n=sc.nextInt();
    int sum=0;
    for( int num = 1 ; num <= n ; num++){
    System.out.println(num);
    sum=sum+num;
    }
    System.out.println(sum);
    }
    }