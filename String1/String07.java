package String1;
import java.util.Scanner;
public class String07 {
	public static int countVowels(String s)
	{
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch == 'a'  || ch=='e' || ch=='i' || ch=='o' || ch=='u' || 
					ch == 'A'  || ch=='E' || ch=='I' || ch=='O' || ch=='U')
			{
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		int res=countVowels(s);
		System.out.println(res);

	}
}
//Write a program to print the number of vowels in a string