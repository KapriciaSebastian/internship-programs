import java.util.Scanner;
class management{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int id;int choice;
        String name;
        System.out.println("Enter name:");
        String Name=sc.nextLine();
        do{
            System.out.println("1.create");
            System.out.println("2.read");
            System.out.println("3.update");
            System.out.println("4.delete");
            System.out.println("5.exit");

            System.out.println("Enter your choice:");
            int choice1=sc.nextInt();
            switch(choice1){
                case 1: System.out.println("Enter ID:");
                        int ID=sc.nextInt();
                        System.out.println("Enter employee name:");
                        String Name1=sc.nextLine();
                        System.out.println("Employee addedd Successfully");
                        break;

                case 2: System.out.println("ID:"+id);
                        System.out.println("Name:"+name);
                        break;
                        
                case 3: System.out.println("Enter new name:");
                        String Name2=sc.nextLine();
                        System.out.println("Updated successfully");
                        break;
                        
                case 4: System.out.println("Enter ID to delete:");
                        Name=" ";
                        id=0;
                        System.out.println("deleted successfully");
                        break;

                case 5: System.out.println("Exit");
                break;
                
                default: System.out.println("Invalid");
            }
        }
        while(choice>6){
            sc.close();
    }
}
}

