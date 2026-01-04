interface A{
    void show();
}

public class lamdaFunction {

    ////////option 1 using anonymous class/////////
    // public static void main(String args[]){
    //     A obj=new A(){
    //         public void show(){
    //             System.out.println("HelloWorld");
    //         }
    //     };
    //     obj.show();
    // }


    ////////option 2 using lambda function/////////
    // public static void main(String args[]){
    //     A obj=()->{
    //             System.out.println("HelloWorlds");
    //         }
    //     ;
    //     obj.show();
    // }

    
    public static void main(String[] args) {
       A obj = ()-> System.out.println("Hello World");
        obj.show();

    }
}
