package String1;
import java.util.Scanner;
public class String21 {
	public static int indexString(String s,char ch)
	{
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==ch)
			{
				return i;
			}
		}
		return -1;
		
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		char ch=scanner.next().charAt(0);
		int res=indexString(s,ch);
		System.out.println(res);
	}
}
//program to print the index of the k in s.
//matrix
//r
//3