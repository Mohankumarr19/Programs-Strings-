package String1;
import java.util.Scanner;
public class String03 {
	public static String reverseString(String s)
	{
		String t="";
		for(int i=s.length()-1;i>=0;i--)
		{
			t=t  + s.charAt(i);
		}
		return t;
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s=scan.nextLine();
		//for(int i=s.length()-1;i>=0;i--)
		//{                                  This is also one type of reverse the string
		//	System.out.print(s.charAt(i));
		//}
		String res=reverseString(s);      //if(s.equals(res)) palindrome same code
		System.out.println(res); 
		//if(s.equals(res))
		//{
		//	System.out.println("Palindrome");
		//}
		//else
		//{
		//	System.out.println("Not palindrome");
		//}
		
	}
}
//write a program to reverse the string  
