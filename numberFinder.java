import java.util.Arrays;
public class  numberFinder {
public static void main (String[]args) {


int [ ] firstArray = {2,5,3,8,7,-3};

int [ ] secondArray = new int [firstArray.length];

		for(int count = 0; count < firstArray.length; count++) {
			if(firstArray[count] % 2 == 0){
				secondArray[count] = firstArray[count] * firstArray[count];
			}
			if(firstArray[count] % 2 != 0){
				secondArray[count] = firstArray[count] +  1;

			}
			

	}

System.out.println(Arrays.toString(secondArray));

}

}

			