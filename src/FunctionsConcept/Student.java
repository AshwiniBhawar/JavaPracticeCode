package FunctionsConcept;

public class Student {
	//Accceptance Criteria:
	//Write a function: get the student marks on the basis of given student name
	//logic: negative marking: -1
	//function name: getStudentMarks(studentName)
	//return: marks
	
	public int getStudentMarks(String studentName) {
		System.out.println("getting student marks...."+studentName);
		int marks=0;
		//int marks=-1;
		if(studentName.equals("Ashwini")) {
			int score=90;
			int negativeMarks=-5;
			marks= score + negativeMarks;		
		}
		
		else if(studentName.equals("Kiran")) {
			int score=80;
			int negativeMarks=-10;
			marks= score + negativeMarks;		
		} 
		
		else if(studentName.equals("Rani")) {
			int score=70;
			int negativeMarks=-70;
			marks= score + negativeMarks;	
		}
		else {
			System.out.println("student not found...."+studentName);
			//marks=-1;
		}
		
		return marks;
	}
	
	public static void main(String[] args) {
		Student s= new Student();
		int marks1=s.getStudentMarks("Kiran");
		System.out.println(marks1);
		int marks2=s.getStudentMarks("Rani");
		System.out.println(marks2);
		int marks3=s.getStudentMarks("Ashwini");
		System.out.println(marks3);
		int marks4=s.getStudentMarks("Ash");
		System.out.println(marks4);
		if(marks3>=0) {
			System.out.println("print marklist");
		}
		else {
			System.out.println("no marksheet as student is not found");
		}
	}
}
