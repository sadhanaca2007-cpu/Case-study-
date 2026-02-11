class Parent{
void show(){System.out.println("Parent method");}
}
class Child extends Parent{
@Override void show(){System.out.println("Child method");}
public static void main(String[] args){
Parent p=new Child();
p.show();
}
}