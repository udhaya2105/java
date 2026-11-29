import java.util.Arrays;

public class selectionsort {
public static void main(String[] args) {
	int[] arr= {4,3,7,2,1};
	for(int i=0;i<arr.length-1;i++)
	{
		int min=i;
		for(int j=i;j<arr.length;j++) {
			if(arr[j]<arr[min])
			{
				int temp=arr[j];
				arr[j]=arr[min];
				arr[min]=temp;
				
			}
		}
	}
	System.out.println(Arrays.toString(arr));
}
}
