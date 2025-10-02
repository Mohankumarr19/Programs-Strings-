package String1;
import java.util.Scanner;
public class String06 {
	public static int countWords(String s)
	{
		int count=0;
		for(int i=0;i<s.length()-1;i++)
		{
			if(s.charAt(i)==' ' && s.charAt(i+1)!=' ') // this not equal condition is important
			{
				count++;
			}
		}
		return s.charAt(0)==' ' ? count :count+1;   // this  equal condition is important
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		int res=countWords(s);
		System.out.println(res);
	}
}
//Write a program to count the number of words in a string