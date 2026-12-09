package FirstProject;

public class ploymorphism {
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ploymorphism d=new ploymorphism();
		d.add(10,20);
		d.add(10,20,30);

	}

}
