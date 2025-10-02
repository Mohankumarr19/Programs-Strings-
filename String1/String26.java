package String1;
import java.util.Scanner;
public class String26 {
	public static int printAllSubString(String s, String s2,int k)
	{
		if(s.length() <k) {
			return -1;
		}
		int count=0;
		
		for(int i=0;i<=s.length()-k;i++)
		{
			String t="";
			for(int j=i;j<i+k;j++)
			{
				t=t+s.charAt(j);
			}
			if(t.equals(s2))
			{
				return count++;                //SMALL CORRECTION
			}
		}
		return count;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String s2=scanner.nextLine();
		int k=scanner.nextInt();
			
		int res=printAllSubString(s,s2,k);
		System.out.println(res);
	}
}
//Program to check whether string 2 is present in string s1.
//mississiippi
//issi
//output:2



	