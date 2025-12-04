class Parent {
    public void sayhello(){
        System.out.println("Hello from Parent class");
    }
}

class Child extends Parent {
    @Override
    public void sayhello(){
        System.out.println("Hello from Child class");
    }
}

public class act2 {
    public static void main(String[] args) {
        Parent p = new Child();
        Parent p1 = new Parent();

        p.sayhello();
        p1.sayhello();
    }
}
