package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {

		int start = 3;
		int end = 2;

		int a[] = {2,7,1,9};
		int b[] = {2,7,1,9};

		System.out.println("ArrayChange: " + Arrays.toString(change(a,b,start,end)));
	}

	public static int[] change (int[] a,int[] b,int start, int end) {

		
		if(end > start) {
			if(Arrays.compare(a,b) == 0) {
				int[] copyA = Arrays.copyOfRange(a, 0, a.length);
				Arrays.sort(copyA);
				int[] array1 = Arrays.copyOfRange(copyA,start,end);

				return array1;

			} else {
				int [] array2 = Arrays.copyOfRange(a, 0 , a.length);

				return array2;
			}
			
			

		} else {
			int[] arrayempty = new int[0];
			return arrayempty;
			//return new int[0];
		}
		
	}
}
