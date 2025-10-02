package String1;
import java.util.Scanner;
public class String14 {
	public static String printLowerCase(String s)
	{
		String t="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>= 'A'  && ch<='Z')
			{
				t=t+(char)(ch+32);
			}
			else
			{
				t=t+ch;
			}
		}
		return t;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=printLowerCase(s);
		System.out.println(res);
	}
}
//Program to conver to uppercase into lowercase
