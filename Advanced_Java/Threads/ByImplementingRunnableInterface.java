// Purpose: Demonstrates creating and running threads by providing Runnable tasks (anonymous class + lambda).
// Step 1: Define Runnable r1 as an anonymous inner class; its run() loops 5 times, prints "hi", and sleeps 500ms (handles InterruptedException).
// Step 2: Define Runnable r2 using a lambda (since Runnable is a functional interface); its run() loops 5 times, prints "hello", and sleeps 500ms (handles InterruptedException).
// Step 3: Create Thread t1 with r1 and Thread t2 with r2.
// Step 4: Start both threads with t1.start() and t2.start() so they run concurrently and interleave "hi"/"hello" output.
// Notes: Shows both anonymous-class and lambda approaches; interruption is simply printed via e.printStackTrace().



public class ByImplementingRunnableInterface {
    public static void main(String[] args){
        //using anonymous inner class
        Runnable r1=new Runnable(){
            public void run(){
                for(int i=0;i<5;i++){
                    System.out.println("hi");
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }
            }
        };

        //Runnable is a functional interface it has only one abstract method run()
   ///using lamda function
        Runnable r2=()->{
                for(int i=0;i<5;i++){
                    System.out.println("hello");
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }
            };
        

        Thread t1= new Thread(r1);
        Thread t2= new Thread(r2);
        t1.start();
        t2.start();
    }
}
