class Parent {
    protected void display() {
        System.out.println("i m inside protected method");
    }
}

class Child extends Parent {
    private void show(){
        System.out.println("i m inside private method");
    }
}

public class act4 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
        
    }
}
