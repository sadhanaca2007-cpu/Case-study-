class Init{
int a; String b;
Init(){a=0;b="Default";}
Init(int x){a=x;b="One";}
Init(int x,String y){a=x;b=y;}
void show(){System.out.println(a+" "+b);}
public static void main(String[] args){
Init i1=new Init(),i2=new Init(5),i3=new Init(10,"Two");
i1.show();i2.show();i3.show();
}
}