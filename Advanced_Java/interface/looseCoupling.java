interface  Computer{
    void  code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("Laptop is coding");
    }
}


class Desktop implements  Computer{
    public void code(){
        System.out.println("Desktop is coding");
    }
}   

class Developer{
    public void develop(Computer device){
        device.code();
    }
}
public class looseCoupling {
    public static void main(String[] args) {
        Developer dev = new Developer();

        Computer myLaptop = new Laptop();
        dev.develop(myLaptop);

        Computer myDesktop = new Desktop();
        dev.develop(myDesktop);
    }
}
