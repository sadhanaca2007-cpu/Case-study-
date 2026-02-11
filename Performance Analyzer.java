import java.util.*;
public class MaxScore{
public static void main(String[]a){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt(),max=Integer.MIN_VALUE;
int[] arr=new int[n];
for(int i=0;i<n;i++){arr[i]=sc.nextInt(); if(arr[i]>max) max=arr[i];}
System.out.println("Max score = "+max);
}
}