class Parent {

int number = 56;

}

class Child extends Parent {

int number = 96;

void printNumber() {

System.out.println(number);

System.out.println(super.number);

}

}

public class act3 {

public static void main(String[] args) {

Child obj = new Child();

obj.printNumber();

}

}