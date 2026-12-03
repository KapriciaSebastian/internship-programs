class employee{
    int id;
    String name;
    double salary;
employee(int i,String n,double s){
    id=i;
    name=n;
    salary=s;
}

void display(){
    System.out.println("Employee ID:"+id);
    System.out.println("Employee name:"+name);
    System.out.println("Salary:"+salary);
}
void calculatesalary(){
    double bonus=5000;
    double totalsalary=salary+bonus;
    System.out.println("Totalsalary:"+totalsalary);
}
public static void main(String[] args){
    employee sc=new employee(108,"Kapricia",20000);
    sc.display();
    sc.calculatesalary();
}

}