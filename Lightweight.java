class Task implements Runnable{
public void run(){
for(int i=1;i<=3;i++)
System.out.println("Running "+i);
}
public static void main(String[] args){
Task t=new Task();
Thread th=new Thread(t);
th.start();
System.out.println("Main thread");
}
}