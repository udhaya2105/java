import java.util.Arrays;

public class CopyElement {
public static void main(String[] args) {
	int[] arr1= {10,20,30,40};
	int[] arr2= {40,60,50};
	int[] temp=new int[arr1.length+arr2.length];
	int j=0;
	for(int i=0;i<arr1.length;i++){
		temp[j]=arr1[i];
		j++;
	}
	for(int i=0;i<arr2.length;i++) {
		temp[j]=arr2[i];
		j++;
	}
	System.out.println(Arrays.toString(temp));
}
}
