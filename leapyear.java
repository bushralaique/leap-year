import java.util.Scanner;
class Main 
{
    public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     int sum=0;
     int b=1;
     System.out.println("HOW MANY VALUES YOU WANT TO SUM UP?");
     int a=sc.nextInt();
     System.out.println("ENTER VALUES");
     while(b<=a)
       {
         int c=sc.nextInt();
         b=b+1;
         sum=sum+c;
       }
     System.out.println(+sum);
    }
}