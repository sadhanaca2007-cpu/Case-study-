import java.util.*;
public class CharCount{
public static void main(String[]a){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine(); char ch=sc.next().charAt(0);
int c=0;
for(int i=0;i<s.length();i++) if(s.charAt(i)==ch) c++;
System.out.println("Count = "+c);
}
}