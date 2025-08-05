package Oops;


public class Empolyee {
	int Empid;
	String Ename;
	String Ejob;
	int Esal;
	
	

public Empolyee(int Empid,String Ename,String Ejob,int Esal) {
		this.Empid=Empid;
		this.Ename=Ename;
		this.Ejob=Ejob;
		this.Esal=Esal;
		}
	void display() {
		System.out.println(Empid);
		System.out.println(Ename);
		System.out.println(Ejob);
		System.out.println(Esal);
		}
    void show() {
    	System.out.println("next Empolyee data");
    }
    public static void main(String[] args) {
		Empolyee emp1=new Empolyee(101,"bharat","tester",20000);
		emp1.display();
		emp1.show();
		
	}
}
