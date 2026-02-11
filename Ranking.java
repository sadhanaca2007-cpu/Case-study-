public class Rank{
public static void main(String[]a){
int[] arr={5,2,9,1,3}; int s=Integer.MAX_VALUE,ss=Integer.MAX_VALUE;
for(int n:arr){
if(n<s){ss=s;s=n;}
else if(n<ss && n!=s) ss=n;}
System.out.println("Smallest="+s);
System.out.println("Second Smallest="+ss);
}
}