class Service{
void work(){System.out.println("No param");}
void work(int a){System.out.println("One:"+a);}
void work(int a,int b){System.out.println("Two:"+(a+b));}
public static void main(String[] args){
Service s=new Service();
s.work();
s.work(5);
s.work(3,4);
}
}