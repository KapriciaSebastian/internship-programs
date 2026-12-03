class identifiers {

    int Age = 20;
    String Name = "Kapricia";

    void display() {
        System.out.println("Name: " + Name);
        System.out.println("Age: " + Age);
    }

    public static void main(String[] args) {

        identifiers sc = new identifiers();
        sc.display();
    }
}