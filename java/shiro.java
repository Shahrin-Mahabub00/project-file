import java.lang.*;
import java.util.*;


public class Student
{
	private String id;
	private String name;
	private float cgpa;
	
	public Student()
	{
	}
	
	public Student(String id, String name, float cgpa)
	{
		this.id=id;
		this.name=name;
		this.cgpa=cgpa;
	}
	
	public void setId(String id)
	{
		this.id=id;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setCgpa(float cgpa)
	{
		this.cgpa=cgpa;
	}
	
	public String getId()
	{
		return this.id;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public float getCgpa()
	{
		return this.cgpa;
	}
	
	public void showDetails()
	{
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.cgpa);
		System.out.println();
	}
}
public class Start
{
	public static void main(String[] args)
	{
		Student arr[]=new Student[4];
		Student s=new Student("1003","mnm",3.0f);
		Student s2=new Student("1004","opo",3.2f);
		Student s3=new Student("1005","wiw",3.5f);
		
		arr[0]=s;
		arr[1]=s2;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==null)
			{
				arr[i]=s3;
			}
			
		}
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=null)
			{
				arr[i].showDetails();
			}
		}
		
		
		Student arr2[]=new Student[3];
		Scanner sc=new Scanner(System.in);
		
		for(int i=0;i<arr2.length;i++)
		{
			if(arr2[i]==null)
			{
				//Student su=new Student(sc.nextLine(), sc.nextLine(), sc.nextFloat());
				arr2[i]=new Student(sc.nextLine(), sc.nextLine(), sc.nextFloat());
				
				sc.nextLine();
			
			}
		}
		
		for(int i=0;i<arr2.length;i++)
		{
			if(arr2[i]!=null)
			{
			
				arr2[i].showDetails();
			}
		}
	}
}