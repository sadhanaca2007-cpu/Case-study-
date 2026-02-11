class Person{void show(){System.out.println("Person");}}
class Student extends Person{void study(){System.out.println("Student");}}
class PGStudent extends Student{
void research(){System.out.println("PG Student");}
public static void main(String[] args){
PGStudent p=new PGStudent();
p.show();
p.study();
p.research();
}
}