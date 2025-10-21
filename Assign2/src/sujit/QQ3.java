package sujit;

class Student{
	String name;
	int age;
	char grade;
	public Student(String name,int age,char grade) {
		this.name=name;
		this.age=age;
		this.grade=grade;
	}
}
public class QQ3 {
	public static void main(String []args) {
		Student ss=new Student("John Doe", 20, 'A');
		System.out.println("Name: "+ss.name);
		System.out.println("Age: "+ss.age);
		System.out.println("Grade: "+ss.grade);
	}

}

