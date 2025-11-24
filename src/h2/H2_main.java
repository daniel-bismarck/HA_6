package h2;

public class H2_main {
	public static void main(String[] args)	{
		int[] a = {1, 2};
		int[] b = {1, 2};
		
		System.out.println(compareArray(a, b));
	}
	
	public static boolean compareArray(int[] a, int[] b)	{
		if(a.length == b.length)	{
			for(int i = 0;i < a.length;i++)	{
				if (a[i] != b[i])
					return false;
			}
			return true;
		}
		else
			return false;
	}
}
