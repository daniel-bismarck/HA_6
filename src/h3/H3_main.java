package h3;

public class H3_main {
	public static void main(String[] args) 	{
		int[] a = {1, 2, 2};
		int[] b = {2, 1, 2};
		
		System.out.println(compareArraysVal(a, b));
	}
	
	public static boolean compareArraysVal(int[] a, int[] b)	{
		if(a.length == b.length)	{
			for(int i = 0;i < a.length;i++)	{
				int counterA = 0;
				int counterB = 0;
				for(int j = 0;j < a.length;j++)	{
					if(a[j] == a[i])
						counterA++;
					if(b[j] == a[i])
						counterB++;
				}
				if(counterA != counterB)
					return false;
			}
			return true;
		}
		else
			return false;
	}
}
