class Student1 {
    int rollNo;
    String name;
    int age;
    void display() {
        System.out.println("Student Details");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.rollNo = 101;
        s1.name = "Kapricia";
        s1.age = 19;
        s1.display();
    }
}       