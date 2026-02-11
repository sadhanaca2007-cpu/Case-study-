import java.util.*;
public class RemoveDup{
public static void main(String[]a){
int[] arr={1,2,2,3,4,4};
Set<Integer> s=new LinkedHashSet<>();
for(int n:arr) s.add(n);
for(int n:s) System.out.print(n+" ");
System.out.println();
}
}