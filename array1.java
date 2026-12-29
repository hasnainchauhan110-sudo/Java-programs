import java.util.*;
class array1{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		 
		 int array[] = new int[5];

        for (int i = 0; i<=4 ; i++) {
            array[i] = sc.nextInt();
        }

	Arrays.sort(array);
	System.out.println("small number = "+array[0]);
	System.out.println("large number = "+array[4]);
	}
	}