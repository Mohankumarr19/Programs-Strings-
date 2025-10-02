package String1;
import java.util.Scanner;
public class String22 {
	public static int indexString(String s,char ch)
	{
		for(int i=s.length()-1;i>=0;i--)
		{
			if(s.charAt(i)==ch)
			{
				return s.length()-1-i;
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
//program to print the index   reverse order of the k in s.
//matrix
//r
//2


	
