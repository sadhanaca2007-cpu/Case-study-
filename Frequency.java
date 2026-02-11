public class Frequency{
public static void main(String[]a){
int[] arr={1,2,2,3,1};
boolean[] v=new boolean[arr.length];
for(int i=0;i<arr.length;i++){
if(v[i]) continue; int c=1;
for(int j=i+1;j<arr.length;j++) if(arr[i]==arr[j]){c++;v[j]=true;}
System.out.println(arr[i]+" = "+c);}
}
}