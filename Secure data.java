class Data{
private int x;
void setX(int a){x=a;}
int getX(){return x;}
public static void main(String[] args){
Data d=new Data();
d.setX(10);
System.out.println("Value:"+d.getX());
}
}