
public class PersonDEMO 
{
	public static void main(String[] args) 
	{
		Person p1 = new Person();
		p1.setFirst(Input.getString("\nEnter the first name: "));
		p1.setMiddle(Input.getString("\nEnter the middle name: "));
		p1.setLast(Input.getString("\nEnter the last name: "));
		p1.setDOB(Input.getString("\nEnter the date of birth: "));
		System.out.println(p1);
	}
}
