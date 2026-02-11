public class Sort{
public static void main(String[]a){
int[] arr={5,3,8,1,2};
for(int i=0;i<arr.length-1;i++)
for(int j=i+1;j<arr.length;j++)
if(arr[i]>arr[j]){
int t=arr[i]; arr[i]=arr[j]; arr[j]=t;}
for(int n:arr) System.out.print(n+" ");
}
}