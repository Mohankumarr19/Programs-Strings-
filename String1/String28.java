package String1;
import java.util.Scanner;
public class String28 {
	public static void printAllSubString(String s)
	{
		String t="";
		for(int size=s.length();size>=1;size--)
		{
			for(int i=0;i<=s.length()-size;i++)
			{
				t="";
				for(int j=i;j<i+size;j++)
				{
					t=t+s.charAt(j);
				}
				if(checkPalindrome(t))
				{

					System.out.println(t);
					return;
				}
			}
		}
	}
	public static boolean checkPalindrome(String s)
	{
		int i=0,j=s.length()-1;
		while(i<j)
		{
			if(s.charAt(i)==s.charAt(j))
			{
				i++;
				j--;
			}
			else
			{
				return false;
			}
		}
		return true;	
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();

		printAllSubString(s);	
	}
}
// Write a program to print longest palindrome  substring
//mississippi
//output:ississi


