package String1;
import java.util.Scanner;
public class String04 {
	public static String checkPalindrome(String s)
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
				return "Not palindrome";
			}
		}
		return "Palindrome";	
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		
		String res=checkPalindrome(s);	
		System.out.println(res);
	}

}
//To check whether the given string is palindrome or not