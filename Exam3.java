import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Exam3 
{
	static Student st1 = new Student();

	public static void main(String[] args) throws FileNotFoundException 
	{	
		do
		{
			System.out.print("\n\tCMPR112 Exam#3: Chapter 1, 2, 3, 4, 5, 6 7, 8, 9 and 10 - Object Oriented Programming (OOP) by Antonio Leana (6-1-2025)");
			System.out.print("\n\t===================================================================================");
			System.out.print("\n\tR. Read in student data file and store into ArrayList");
			System.out.print("\n\tA. Add a new student to the ArrayList");
			System.out.print("\n\tS. Search for an exiting student ID and display the student's information");
			System.out.print("\n\tD. Display ALL students' information");
			System.out.print("\n\tX. Exit");
			System.out.print("\n\t===================================================================================");
			
			char userChoice = Input.getChar("\n\tOption : ", true);

			switch(userChoice)
			{
			case 'R': optionR();// while loop not for loop
				break;
			case 'A': optionA();
				break;
			case 'S': optionS();
				break;
			case 'D': optionD();
				break;
			case'X': System.exit(0);
				break;
			default: 
			System.out.println("ERROR : Invalid option, try again.");
			userChoice = Input.getChar("\n\tOption : ", true);
				break;
			}
		}while(true);
	}
	
	static void optionR() throws FileNotFoundException
	{
		String input[] = new String[1];
		String inputSplit[] = new String[9];  
		
		String fileName = Input.getString("\n\tEnter the text file name (STUDENT_DATA.txt) : ");
		
		File objectsFile = new File(fileName);

		Scanner file = new Scanner(objectsFile);
		 
		
		while(file.hasNextLine() == true)		
		{
			int a = 0;
			double doubleSplit, secondSplit = 0;
			
			input[a] = file.nextLine();
			inputSplit = input[a].split(",");
			
			
		}
		
		//for(int a = 0; a < inputSplit.length; a++)
		//System.out.println(inputSplit[a]);
			
		
		st1.setID(Integer.parseInt(inputSplit[0]));
		st1.setFirst(inputSplit[1].trim());
		st1.setMiddle(inputSplit[2]);
		st1.setLast(inputSplit[3]);
		st1.setDOB(inputSplit[4]);
		
		String[] discussionString = inputSplit[5].split(" ");
		
		for(int a = 0; a < discussionString.length; a++)
		{
			float discussionFloat = Float.parseFloat(discussionString[a]);
			
			st1.setDiscussionScore(discussionFloat, a);
		}
		
		String[] quizString = inputSplit[6].split(" ");
		
		for(int a = 0; a < 10; a++)
		{
			float quizFloat = Float.parseFloat(quizString[a]);
			
			st1.setQuizScore(quizFloat, a);
		}
		
		String[] assignmentString = inputSplit[7].split(" ");
		
		for(int a = 0; a < assignmentString.length; a++)
		{
			float assignmentFloat = Float.parseFloat(assignmentString[a]);
			
			st1.setAssignmentScore(assignmentFloat, a);
		}
		
		String[] examString = inputSplit[8].split(" ");
		
		for(int a = 0; a < examString.length; a++)
		{
			float examFloat = Float.parseFloat(examString[a]);
			
			st1.setExamScore(examFloat, a);
		}
		
		file.close();
	}
	static void optionA()
	{
		
		//set student info
		st1.setID(Input.getInteger("\nEnter the student's ID: " , true));
		st1.setFirst(Input.getString("Enter the student's first name: ", false));
		st1.setMiddle(Input.getString("Enter the student's middle name: ", false));
		st1.setLast(Input.getString("Enter the student's last name: ", false));
		st1.setDOB(Input.getString("Enter the student date of birth: ", false));
		
		int index = 1;
		for (int i = 0; i < 10; i++)
			st1.setDiscussionScore((float)Input.getDouble("\nEnter the score for discussion #" + index++ + " : ", 0, 10.0), i);
		
		index = 1;
		for (int i = 0; i < 10; i++)
			st1.setQuizScore((float)Input.getDouble("\nEnter the score for quiz #" + index++ + " : ", 0, 25.0), i);
		
		index = 1;
		for (int i = 0; i < 10; i++)
			
			st1.setAssignmentScore((float)Input.getDouble("\nEnter the score for assignment #" + index++ +" : ", 0, 100.0), i);
	
		index = 1;
		for (int i = 0; i < 3; i++)
			st1.setExamScore((float)Input.getDouble("\nEnter the score for exam =" + index++ + " : ", 0, 100.0), i);
		
		System.out.println(st1);
	}
	
	static void optionS()
	{
		int userSearch;
		
		userSearch = Input.getInteger("\nEnter a student ID number to search : ", true);
		
		if(userSearch == st1.getID())
		{
			System.out.println(st1);
		}
		else
			System.out.println("\n\tERROR : No matching ID number found");
	}
	
	static void optionD()
	{
		System.out.println(st1);

	}
}

