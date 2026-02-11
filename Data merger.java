public class Merge{
public static void main(String[]a){
int[] x={1,2,3},y={4,5,6};
int[] z=new int[x.length+y.length];
int k=0;
for(int i=0;i<x.length;i++) z[k++]=x[i];
for(int j=0;j<y.length;j++) z[k++]=y[j];
for(int n:z) System.out.print(n+" ");
}
}