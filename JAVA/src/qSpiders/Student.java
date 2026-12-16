package qSpiders;

import java.util.Objects;

public class Student {
		String name;
		int age;
		int marks;
		Student(String name, int age, int marks){
			this.name = name;
			this.age = age;
			this.marks = marks;
		}


	@Override
	public int hashCode() {
		return Objects.hash(name, age, marks);
	}

}

//public class Main {
//	 public static void main(String[] args) {
//		 	Student s1 = new Student("Pal",20,56);
//		 	Student s2 = new Student("Pal",20,56);
//		 	System.out.println(s1.hashCode());
//		 	System.out.println(s2.hashCode());
//		}
//}
