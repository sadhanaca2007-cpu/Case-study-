import java.util.*;
public class DupChar{
public static void main(String[]a){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
for(int i=0;i<s.length();i++)
for(int j=i+1;j<s.length();j++)
if(s.charAt(i)==s.charAt(j)){ System.out.println("Duplicate: "+s.charAt(i)); break;}
}
}