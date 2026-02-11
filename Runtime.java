class Base{
void show(){System.out.println("Base method");}
}
class Child extends Base{
void show(){System.out.println("Child method");}
public static void main(String[] args){
Base b=new Child();
b.show();
}
}