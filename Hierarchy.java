class Employee{
void work(){System.out.println("Employee working");}
}
class Manager extends Employee{
void manage(){System.out.println("Manager managing");}
public static void main(String[] args){
Manager m=new Manager();
m.work();
m.manage();
}
}