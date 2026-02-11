class MyEx extends Exception{
MyEx(String m){super(m);}
}
public class Test{
static void check(int a)throws MyEx{
if(a<0)throw new MyEx("Invalid input");
}
public static void main(String[] args){
try{check(-1);}catch(MyEx e){System.out.println(e.getMessage());}
}
}