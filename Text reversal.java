import java.util.*;
public class ReverseText{
public static void main(String[]a){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine(),r="";
for(int i=s.length()-1;i>=0;i--) r+=s.charAt(i);
System.out.println("Reversed = "+r);
}
}