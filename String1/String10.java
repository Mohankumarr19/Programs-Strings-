package String1;
import java.util.Scanner;
public class String10 {
	public static String removeSpecialCharacters(String s)
	{
		String t="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A'  && ch<='Z'  || ch>='a'  && ch<='z')
			{
				t=t + ch;
			}
			
		}
		return t;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=removeSpecialCharacters(s);
		System.out.println(res);

	}
}
//Program to remove all the special characters from the string 