package String1;

import java.util.Scanner;

public class String30 {
	public static int countWords(String s)
	{
		int count=0;
		for(int i=0;i<s.length()-1;i++)
		{
			if(s.charAt(i)==' ' && s.charAt(i+1)!=' ') 
			{
				count++;
			}
		}
		return s.charAt(0)==' ' ? count :count+1;  
	}
	public static String reverse(String s)
	{
		String t="";
		for(int i=s.length()-1;i>=0;i--)
		{
			t=t  + s.charAt(i);
		}
		return t;
	}
	public static String[] split(String s)
	{
		int n=countWords(s);
		String t="";
		String[] ar=new String[n];
		int j=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)!=' ')
			{
				t=t+s.charAt(i);
			}
			else if(t.length()>0)
			{
				ar[j]=t;
				j++;
				t="";
						
			}
		}
		ar[j]=t;
		return ar;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine().trim();

		String [] arr=split(s);	
		//India is my country
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(reverse(arr[i])+" ");  //Reverse each word
		}
		System.out.println();
		
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");  //Reverse line
		}
		System.out.println();
		
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(reverse(arr[i])+" ");  //Reverse each word
		}
		System.out.println();
		
		
		for(int i=1;i<arr.length;i=i+2)
		{
			System.out.print( arr[i]+arr[i-1]+" ");// 1234   21 43
		}
		System.out.println();
		
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.print( arr[i]+arr[i].length()+" ");// counting words adding  ------>> India5
		}
		System.out.println();
		
		
		for(int i=0,j=arr.length-1;i<j;i++,j--)
		{
			System.out.print( arr[i]+arr[j]+" ");//1234   14 23
		}
		System.out.println();
		
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+arr[i].length()+" ");// counting words adding  ------>> India5
		}
		System.out.println();
		
		
	}
}
//It works only EVEN NUMBER OF WORDS



	