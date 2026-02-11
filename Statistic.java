public class Stats{
public static void main(String[]a){
int[] arr={10,20,30,40};
int sum=0;
for(int n:arr) sum+=n;
double avg=(double)sum/arr.length;
System.out.println("Sum="+sum);
System.out.println("Average="+avg);
}
}