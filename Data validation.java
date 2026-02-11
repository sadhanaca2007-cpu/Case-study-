public class Validate{
public static void main(String[]a){
int[] x={1,2,3},y={1,2,3};
boolean same=x.length==y.length;
for(int i=0;i<x.length && same;i++)
if(x[i]!=y[i]) same=false;
if(same) System.out.println("Identical");
else System.out.println("Not Identical");
}
}