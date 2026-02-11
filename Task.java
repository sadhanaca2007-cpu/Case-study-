class Task extends Thread{
public void run(){
for(int i=1;i<=3;i++)
System.out.println("Task running "+i);
}
public static void main(String[] args){
Task t=new Task();
t.start();
System.out.println("Main thread");
}
}