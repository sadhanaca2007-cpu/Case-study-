class PThread extends Thread{
public void run(){System.out.println(getName()+" Priority:"+getPriority());}
public static void main(String[] args){
PThread t1=new PThread();
PThread t2=new PThread();
t1.setPriority(Thread.MIN_PRIORITY);
t2.setPriority(Thread.MAX_PRIORITY);
t1.start();
t2.start();
}
}