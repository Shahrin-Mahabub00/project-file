package encap;
public class Student{
	int id;
	String name;
	double cgpa;
	// set method
	public void setId(int i){
		this.id = i;
	}
	public void setName(String n){
		this.name = n;
	}
	public void setCgpa(double c){
		this.cgpa = c;
	}
	// get method
	public int getId(){
		return id;
	}
	public String getName(){
		return name;
	}
	public double getCgpa(){
		return cgpa;
	}
	public static void main(String[] args){
		Student s1 = new Student();
		s1.setId(24-56212-1);
		s1.setName("Sama");
		s1.setCgpa(4.00);
		
		System.out.println("Id: " + s1.getId());
		System.out.println("Name: " + s1.getName());
		System.out.println("Cgpa: " + s1.getCgpa());
	}
}