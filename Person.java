
public class Person 
{
	private String lastName, middleName, firstName, DOB;
	
	public Person()
	{
		lastName = "unknown";
		middleName = "unknown";
		firstName = "unknown";
		DOB = "unknown";
	}
	public Person(String newLast, String newMiddle, String newFirst, String newDOB)
	{
		lastName = newLast;
		middleName = newMiddle;
		firstName = newFirst;
		DOB = newDOB;
	}
	void setLast(String newLast)
	{
		lastName = newLast;
	}
	String getLast()
	{
		return lastName;
	}
	void setMiddle(String newMiddle)
	{
		middleName = newMiddle;
	}
	String getMiddle()
	{
		return middleName;
	}
	public void setFirst(String newFirst)
	{
		firstName = newFirst;
	}
	public String getFirst()
	{
	return firstName;
	}
	public void setDOB(String newDOB)
	{
		DOB = newDOB;
	}
	public String getDOB()
	{
		return DOB;
	}
	public String toString()
	{
	String temp = "";
	temp += String.format("\nLast Name : %s", lastName);
	temp += String.format("\nMidle Name : %s", middleName);
	temp += String.format("\nFirst Name : %s", firstName);
	temp += String.format("\nDOB : %s", DOB);
	return temp;
	}
}
