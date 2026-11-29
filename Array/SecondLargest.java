
public class SecondLargest {
public static int secondlargest(int[] arr)
{
	int large=Integer.MIN_VALUE;
	int seclarge=Integer.MIN_VALUE;
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]>large) {
			seclarge=large;
			large=arr[i];
		}
		else if(arr[i]<large&&arr[i]>seclarge)
		{
			seclarge=arr[i];
		}
	}
	if(seclarge==Integer.MIN_VALUE)
	{
		return -1;
	}
	return seclarge;
}
public static void main(String[] args) {
	int[] arr= {10,20,30,40};
	System.out.println(secondlargest(arr));
}
}
