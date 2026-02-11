class SI{
double calc(double p,double r,double t){return(p*r*t)/100;}
}
public class Interest{
public static void main(String[]a){
SI o=new SI();
double si=o.calc(1000,5,2);
System.out.println("Simple Interest:"+si);
}
}