package src.sujit;

public class QQ2 {

	public static void main(String [] arge) {
		 int a[]= {10,20,30,40,50};
		 int sum=0;
		 int small=0,large=0;
		 System.out.print("Array elements: ");
		 for(int i=0;i<a.length;i++) {
			 System.out.print(a[i]+',');
			 sum=sum+a[i];
			 if(a[i]>large) {
				 large=a[i];
			 }
			 if(a[i]<small) {
				 small=a[i];
			 }
			 
		 }
		 System.out.println("Sum of array elements: "+sum);
		 System.out.println("Average of array elements: "+sum/a.length);
		 System.out.println("Largest element: "+large);
		 System.out.println("Smallest element: "+small);
		
	}
}
