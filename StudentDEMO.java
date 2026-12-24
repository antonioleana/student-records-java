
public class StudentDEMO 
{

	public static void main(String[] args) 
	{
		Student st1 = new Student();
		st1.setFirst(Input.getString("\nEnter the first name : "));
		st1.setMiddle(Input.getString("\nEnter the middle name : "));
		st1.setLast(Input.getString("\nEnter the last name : "));
		st1.setDOB(Input.getString("\nEnter the date of birth : "));
		st1.setID(Input.getInteger("\nEnter an ID: " , true));
		for (int i = 0; i < 10; i++)
		st1.setDiscussionScore((float)Input.getDouble("\nEnter a score : ", 0, 10.0), i);
		System.out.println(st1);
	}

}
