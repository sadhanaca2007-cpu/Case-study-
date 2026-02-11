import java.util.*;
public class Power{
public static void main(String[]a){
Scanner sc=new Scanner(System.in);
System.out.print("base exp: ");
int b=sc.nextInt(),e=sc.nextInt(),p=1;
for(int i=1;i<=e;i++) p*=b;
System.out.println("Power = "+p);
}
}