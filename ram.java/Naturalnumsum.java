import java.util.Scanner;
//print 1 to n natural number sum
public class Naturalnumsum{
    public static void main(String[]args){
    Scanner sc =new Scanner (System.in);
    System.out.println("enter a number:");
    int n=sc.nextInt();
    
    int sum=0;
    int num=1;
    while(num<=n){

        System.out.println(num);
        sum=sum+num;
        num=num+1;
    }
    System.out.println(sum);
    }
    }