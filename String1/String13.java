package String1;
import java.util.Scanner;
public class String13 {
	public static void rerrangeString(String s)
	{
		String t1="";
		String t2="";
		int t3=0;
		
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A'  && ch<='Z')
			{
					t1=t1+ch;
			}
			else if(ch>='a'  && ch<='z')
			{
					t2=t2+ch;		
			}
		}
		System.out.println(t1.toLowerCase()+""+t2.toUpperCase()+" ");
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		rerrangeString(s);	
	}
}

//ASSIGNMENT QUESTION 
	
