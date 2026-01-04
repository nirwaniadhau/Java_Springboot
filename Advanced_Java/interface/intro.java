interface A{
    void show();
    void config();
}

class B implements A{
    @Override
public void show() {
    System.out.println("Hello World");
}

@Override
public void config() {
    System.out.println("Configuration done");
}
}
 

public class intro{
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.config();
    }
}
