package StudentRegisteration;

public class StudentService {

	public Student registerStudent(int id, String name, int age,String course) throws InvalidAgeExceptions {
		if(age <18) {
			throw new InvalidAgeExceptions("Age must be 18 or above");
		}
		
		return new Student(id, name, age, course);
	}
}
