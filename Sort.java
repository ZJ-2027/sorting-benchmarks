import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

public class Sort {

public static long comparisons = 0;	
public static long swaps = 0;	
public static int n = 0;
	
public static void main(String[] args) {
		
		//int array[] =  {9, 1, 8, 2, 7, 3, 6, 4, 5};
		int[] number = new int[1000000];
		String inFile = "..\\sortme1000000.txt";
		
		
		
		importFile(number, inFile);
		
		
		for(int count = 100000; count <= 1000000; count+= 100000)
		{
			
			System.out.println("BubbleSort " + count);
			//importFile(number, inFile);
			bubbleSort(number, count);

			
			//System.out.println("\nSelectionSort " + count);

			//importFile(number, inFile);
			//selectionSort(number, count);
		//	System.out.println("**********************************\nInsertionSort " + count);
			
			//importFile(number, inFile);
			//insertionSort(number, count);
			
			//importFile(number, inFile);
			//System.out.println("\nQuickSort " + count);
			//runQuickSort(number, count);

			//importFile(number, inFile);
			//System.out.println("\nMergeSort " + count);
			//mergeSort(number, count);
		}
		
	}

private static void mergeSort(int[] array, int count)
{
	int[] choppedArray = new int[count];
	for (int i = 0; i < count; i++)
	{
		choppedArray[i] = array[i];
	}
	swaps = 0;
	comparisons = 0;
	Instant start = Instant.now();	
	
	mergeSort(choppedArray);
	
	Instant finish = Instant.now();
	long elapsed = (long)Duration.between(start, finish).toMillis();
	
	System.out.println("Sorted " + count + " Comparisons: " + comparisons + " Swaps: " + swaps + " Millisecond: " + elapsed);
	
}

private static void mergeSort(int[] array) {
	
	int length = array.length;
	if (length <= 1) return; //base case
	
	int middle = length / 2;
	int[] leftArray = new int[middle];
	int[] rightArray = new int[length - middle];
	
	int i = 0; //left array
	int j = 0; //right array
	
	for(; i < length; i++) {
		if(i < middle) {
			leftArray[i] = array[i];
		}
		else {
			rightArray[j] = array[i];
			j++;
		}
	}
	mergeSort(leftArray);
	mergeSort(rightArray);
	merge(leftArray, rightArray, array);
}

private static void merge(int[] leftArray, int[] rightArray, int[] array) {
	
	int leftSize = array.length / 2;
	int rightSize = array.length - leftSize;
	int i = 0, l = 0, r = 0; //indices
	
	//check the conditions for merging
	while(l < leftSize && r < rightSize) {
		comparisons++;
		if(leftArray[l] < rightArray[r]) {
			array[i] = leftArray[l];
			i++;
			l++;
		}
		else {
			array[i] = rightArray[r];
			swaps++;
			i++;
			r++;
		}
	}
	while(l < leftSize) {
		array[i] = leftArray[l];
		i++;
		l++;
	}
	while(r < rightSize) {
		array[i] = rightArray[r];
		i++;
		r++;
	}
}


public static void runQuickSort(int[] number, int count) 
{
	swaps = 0;
	comparisons = 0;
	
	Instant start = Instant.now();	

	quickSort(number, 0, count -1);
	
	Instant finish = Instant.now();
	long elapsed = (long)Duration.between(start, finish).toMillis();
	System.out.println("Sorted " + count + " Comparisons: " + comparisons + " Swaps: " + swaps + " Millisecond: " + elapsed);
	
	
	if (count < 100)
	{
		for( int i = 0; i<=count ; i++)
		{
			System.out.println(number[i]);
		}
	}
}

private static void quickSort(int[] array, int start, int end) {
	
	if(end <= start) return; //base case
	
	int pivot = partition(array, start, end);
	quickSort(array, start, pivot - 1);
	quickSort(array, pivot + 1, end);		
}

private static int partition(int[] array, int start, int end) {
	
	int pivot = array[end];
	int i = start - 1;
	
	for(int j = start; j <= end; j++) {
		comparisons++;
		if(array[j] < pivot) {
			i++;
			int temp = array[i];
			array[i] = array[j];
			array[j] = temp;
			swaps++;
		}
	}
	i++;
	int temp = array[i];
	array[i] = array[end];
	array[end] = temp;
	swaps++;
	
	return i;
}
	
	private static void importFile(int[] number, String inFile) 
	{
		try
		{
			FileReader fr = new FileReader(inFile);
			BufferedReader br = new BufferedReader(fr);
			
			String line = "";
			int index = 0;
			
			while((line = br.readLine()) != null)
			{
				number[index++] = Integer.parseInt(line); 
			}
		}
		catch(IOException e)
		{
			System.out.println("File Error: " + inFile);
		}
}

	private static void selectionSort(int[] array, int count) 
	{
		long comparisons = 0;
		long swaps = 0;
		
		Instant start = Instant.now();
		
		for(int i = 0; i < count - 1; i++) 
		{
			int min = i;
			for(int j = i + 1; j < count; j++) 
			{
				comparisons++;
				if(array[min] > array[j]) 
				{
					min = j;
				}
			}
			
			swaps++;
			int temp = array[i];
			array[i] = array[min];
			array[min] = temp;
		}

		Instant finish = Instant.now();
		long elapsed = (long)Duration.between(start, finish).toMillis();
		System.out.println("Sorted " + count + " Comparisons: " + comparisons + " Swaps: " + swaps + " Millisecond: " + elapsed);
		

		
	}


	public static void bubbleSort(int array[], int count) 
	{
		long comparisons = 0;
		long swaps = 0;
		
		Instant start = Instant.now();	
		for(int i = 0; i < count - 1; i++) 
		{
			for(int j = 0; j < count - i - 1; j++) 
			{
				comparisons++;
				if(array[j] > array[j+1]) 
				{
					int temp = array[j];
					array[j] = array[j+1];
					array[j+1] = temp;
					swaps++;
				}
			}
		}
		Instant finish = Instant.now();
		long elapsed = (long)Duration.between(start, finish).toMillis();
		System.out.println("Sorted " + count + " Comparisons: " + comparisons + " Swaps: " + swaps + " Millisecond: " + elapsed);
		
	}
	


	private static void insertionSort(int[] array, int count) 
	{
		long comparisons = 0;
		long swaps = 0;
		
		Instant start = Instant.now();	
		
		for(int i = 1; i < count; i++) 
		{
			int temp = array[i];
			int j = i - 1;
			
			while(j >= 0 && array[j] > temp) 
			{
				comparisons++;
				array[j + 1] = array[j];
				j--;
			}
			array[j + 1] = temp;
			swaps++;
		}
		Instant finish = Instant.now();
		long elapsed = (long)Duration.between(start, finish).toMillis();
		System.out.println("Sorted " + count + " Comparisons: " + comparisons + " Swaps: " + swaps + " Millisecond: " + elapsed);
		

	}
}
