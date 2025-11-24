package h1;

public class H1_main {
	public static void main(String[] args)	{
		int[] a = {1, 2};
		int[] b = {2, 1};
		
		System.out.println(isMirrorArray(a, b));
	}
	
	public static boolean isMirrorArray(int[] a, int[] b)	{
		if(a.length == b.length)	{
			for(int i = 0;i < a.length;i++)	{
				if (a[i] != b[b.length - 1 - i])
					return false;
			}
			return true;
		}
		else
			return false;
	}
}
