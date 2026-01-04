class A extends Thread{
    public void run(){
        for(int i=0;i<50;i++){
            System.out.println("hi");
            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        
    }
}
class B extends Thread{
    public void run(){
        for(int i=50;i<100;i++){
            System.out.println("hello");
            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}

public class ByExtendingThreadClass{
    public static void main( String[] args){
       A a= new A();
       B b= new B ();
       System.out.println(a.getPriority());
       b.setPriority(Thread.MAX_PRIORITY);
       //priority ranges from 1 to 10 
       //default priority is 5
       System.out.println(b.getPriority());

       a.start();
       
        try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
       b.start();
    }
}