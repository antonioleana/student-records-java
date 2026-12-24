
public class Student extends Person
{
	private int ID;
	private int discussionsSize;
	private int quizzesSize;
	private int assignmentsSize;
	private int examsSize;
	private float[] DiscussionScores;
	private float[] QuizScores;
	private float[] AssignmentScores;
	private float[] ExamScores;
	
	public void setID(int id)
	{
		ID = id;
	}
	public int getID()
	{
		return ID;
	}
	public void setDiscussionScore( float score, int index )
	{
		DiscussionScores[index] = score;
	}
	public float getDiscussionScore(int index)
	{
		return DiscussionScores[index];
	}
	public void setQuizScore( float score, int index )
	{
		QuizScores[index] = score;
	}
	public float getQuizScore(int index)
	{
		return QuizScores[index];
	}
	public void setAssignmentScore( float score, int index )
	{
		AssignmentScores[index] = score;
	}
	public float getAssignmentScore(int index)
	{
		return AssignmentScores[index];
	}
	public void setExamScore( float score, int index )
	{
		ExamScores[index] = score;
	}
	public float getExamScore(int index)
	{
		return ExamScores[index];
	}
	public Student()
	{
		ID = -1;
		discussionsSize = 10;
		quizzesSize = 10;
		assignmentsSize = 10;
		examsSize = 3;
		DiscussionScores = new float[discussionsSize];
		for (int i = 0; i <discussionsSize; i++)
			DiscussionScores[i] = 0.0f;
		QuizScores = new float[quizzesSize];
		for (int i = 0; i <discussionsSize; i++)
			QuizScores[i] = 0.0f;
		AssignmentScores = new float[assignmentsSize];
		for (int i = 0; i <discussionsSize; i++)
			AssignmentScores[i] = 0.0f;
		ExamScores = new float[examsSize];
		for (int i = 0; i <examsSize; i++)
			ExamScores[i] = 0.0f;
	}
	public Student(int dSize, int qSize, int aSize, int eSize)
	{
		ID = -1;
		discussionsSize = dSize;
		quizzesSize = qSize;
		assignmentsSize = aSize;
		examsSize = eSize;
		DiscussionScores = new float[discussionsSize];
		for (int i = 0; i <discussionsSize; i++)
			setDiscussionScore(0.0f,i);
		QuizScores = new float[quizzesSize];
		for (int i = 0; i <discussionsSize; i++)
			QuizScores[i] = 0.0f;
		AssignmentScores = new float[assignmentsSize];
		for (int i = 0; i <discussionsSize; i++)
			AssignmentScores[i] = 0.0f;
		ExamScores = new float[examsSize];
		for (int i = 0; i <examsSize; i++)
			ExamScores[i] = 0.0f;
	}
	public String toString()
	{
		String temp = "";
		temp += super.toString();
		temp += String.format("\nID: %d", ID);
		
		temp += "\nDiscussions : |";
		for (int i = 0; i < discussionsSize; i++)
			temp += String.format(" %.2f |", getDiscussionScore(i));
		temp += "\nQuizzes : |";
		for (int i = 0; i < quizzesSize; i++)
			temp += String.format(" %.2f |", QuizScores[i]);
		temp += "\nAssignments : |";
		for (int i = 0; i < assignmentsSize; i++)
			temp += String.format(" %.2f |", AssignmentScores[i]);
		temp += "\nExams : |";
		for (int i = 0; i < examsSize; i++)
			temp += String.format(" %.2f |", ExamScores[i]);
		
		return temp;
	}
}
