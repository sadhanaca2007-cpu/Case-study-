abstract class Shape{abstract double area();}
class Circle extends Shape{double r=2;double area(){return 3.14*r*r;}}
class Rect extends Shape{double l=3,b=4;double area(){return l*b;}}
public class Test{
public static void main(String[] args){
Shape s1=new Circle();
Shape s2=new Rect();
System.out.println(s1.area());
System.out.println(s2.area());
}
}