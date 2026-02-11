interface Pay{void pay();}
class Card implements Pay{public void pay(){System.out.println("Card Payment");}}
class UPI implements Pay{public void pay(){System.out.println("UPI Payment");}}
public class Test{
public static void main(String[] a){
Pay p1=new Card();
Pay p2=new UPI();
p1.pay();
p2.pay();
}
}