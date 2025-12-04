class Student {
    int id;
    String name;
    float fee;

    public Student() {
        System.out.println("Constructor created");
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("name of the student is: " + this.id);
        System.out.println("name of the student is: " + this.name);
        
    }

    Student(int id, String name, float fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
        System.out.println("last method: " + this.id + " " + this.name + " " + this.fee);
    }

    
}

public class act1 {
    public static void main(String[] args) {


        Student s1 = new Student();
        Student s2 = new Student(101, "Dev");
        Student s3 = new Student(102, "Ashish", 1500.50f);


    }
        
        
}