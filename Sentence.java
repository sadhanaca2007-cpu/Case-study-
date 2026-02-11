import java.util.*;
public class Longest{
public static void main(String[]a){
java.util.Scanner sc=new java.util.Scanner(System.in);
String s=sc.nextLine();
String max="";
for(String w:s.split(" ")) if(w.length()>max.length()) max=w;
System.out.println("Longest="+max);
}
}