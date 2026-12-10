package FirstProject;




import java.util.ArrayList;

public class Listt {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        // CREATE
        list.add("Apple");
        list.add("Mango");
        list.add("Orange");
        System.out.println("Create: " + list);

        // READ
        System.out.println("Read: " + list);

        // UPDATE
        list.set(1, "Banana");
        System.out.println("Update: " + list);

        // DELETE
        list.remove("Orange");
        System.out.println("Delete: " + list);

    }
}


	}

}
