
public class SecondMinimum {
	public static int secondMinimum(int[] arr)
	{
		int min=Integer.MAX_VALUE;
		int secMin=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min) {
				secMin=min;
				min=arr[i];
			}
			else if(arr[i]>min&&arr[i]<secMin)
			{
				secMin=arr[i];
			}
		}
		if(secMin==Integer.MAX_VALUE)
		{
			return -1;
		}
		return secMin;
	}
	public static void main(String[] args) {
		int[] arr= {10,20,30,40};
		System.out.println(secondMinimum(arr));
	}
	}


