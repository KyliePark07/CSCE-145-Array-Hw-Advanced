
public class array_hw_advanced {
//Problem 1.1: Linear Search with Position Tracking
	public static int[] findAllOccurrences(int[] arr, int target) {
		if (arr.length==0 ||arr==null) {
			return new int[0];
		}
		int counter = 0;
		for (int i=0; i<=arr.length-1; ++i) {
			if (arr[i] == target) {
				counter++; //The purpose of the counter is to help us decide the length of the new array
			}
		}
		int index= 0;
		int[] new_arr=new int[counter]; 
    	for (int i=0; i<=arr.length -1; ++i) {
    		if (arr[i] == target) {
    			new_arr[index]=i;
    			index++; //This code is building our new array by adding the indices where the target occurs and then we increment the index so it isn't overwritten
    		}
    	}
    	return new_arr;
	}

	
//Problem 1.2: Array Equality Checker
	public static boolean arraysEqual(int[] arr1, int[] arr2) {
		if (arr1==null||arr2==null) {
			return false;	
		}
		boolean equalArrays = false;
		int counter = 0;
		if(arr1.length==arr2.length) { //To be identical, they have to be the same length so this will narrow it down pretty fast
			for(int i=0; i<=arr1.length -1; ++i) {
				if(arr1[i]==arr2[i]) {
					counter++; //Counts how many indices are the same in each
				}
			}
			if(counter==arr1.length) {
				equalArrays=true; //if the counter has the same number of indices as one of the arrays (since they are the same length) that means they are identical cause every index lines up
			}
		}else {
			equalArrays = false; //if they aren't the same length then it is automatically false!
		}
		return equalArrays;
		}
	
		
//Problem 1.3: Subsequence Finder
	public static boolean isSubsequence(int[] main, int[] sub) {
		if(main.length ==0) { //if there is an empty main then there is nothing to search in
			return false;
		}
		if(sub.length==0) { //if the array is empty then it could technically be a subsequence of any array
			return true;
		}
		int sub_index =0;
		for(int i=0; i<main.length; i++) {
			if(main[i] ==sub[sub_index]) { //if the main array at i is equal to the sub at any index in sub then we increment the sub_index
				sub_index++;
			}
			if(sub_index ==sub.length) { //if we end up finding all elements of the sub then we know a subsequence was found
				return true;
			}
		}
		return false;
	}
	
	
	
//Problem 2.1: Merge Arrays
	public static int[] mergeSorted (int[] arr1, int[] arr2) {
		if (arr1 == null && arr2 == null) {
			return new int[0];
		}
		if (arr1 == null) { 
			return arr2;
		}
		if (arr2 == null) { 
	    	return arr1;
		}
	    if (arr1.length == 0) { 
	    	return arr2;
	    }
	    if (arr2.length == 0) {
	    	return arr1;
	    }
		int[] newArray= new int[arr1.length + arr2.length];
		for (int i=0; i< arr1.length; i++) { //We have to merge the arrays first to then sort them. 
			newArray[i]=arr1[i];
			}
		for (int i=0; i<arr2.length; i++) {
			newArray[arr1.length + i]=arr2[i];
		}
		for(int i=0; i<newArray.length-1;i++) { //Referenced notes about Selection Sort to do this!
			int minimum_index=i;
			for(int j=i+1; j<newArray.length; j++) {
				if (newArray[j]<newArray[minimum_index]) {
					minimum_index=j;
				}
			}
			int temp_val= newArray[i];
			newArray[i]=newArray[minimum_index];
			newArray[minimum_index]=temp_val;
		}
		return newArray;
	}
	

	
	
//Problem 2.2: Array Partitioning
	public static int[] partitionArray(int[] arr, int pivot) {
		if (arr.length==0 ||arr==null) {
			return new int[0];
		}
		int index=0;
		int[] newArray= new int[arr.length];
		for (int i=0; i<=arr.length-1; i++) { //This takes care of the values less than the pivot because the index is starting at 0 so those values will come first
			if(arr[i]<pivot) {
				newArray[index]=arr[i];
				index++;
			}
		}
		newArray[index]=pivot; //Once those smaller values are done, we have to add the pivot after them so I just did that here
		index++;
		
		for (int i=0; i<=arr.length-1; i++) { //This is to take care of those values that are greater than the pivot. That index is still incrementing so itll come after that pivot index
			if(arr[i]>pivot) {
				newArray[index]=arr[i];
				index++;
			}
		}
		return newArray;
	}
	
	
	
	
//Problem 2.3: Interleave Arrays
	public static int[] interleave(int[] arr1, int[] arr2) { //This was really similar to that zipString we did in the string manipulation lab
		if (arr1==null && arr2==null) {
			return new int[0];
		}
		if(arr1==null) {
			return arr2;
		}
		if(arr2==null) {
			return arr1;
		}
		int[] newArray= new int[arr1.length + arr2.length]; //The new array will have both arr1 and arr2 values
		int index = 0;
		for(int i=0; i<arr1.length || i<arr2.length; ++i) {//The or statement here takes care of one of the arrays being longer or shorter than the other
			if(i<arr1.length) { //These will have them add the values alternating until the shorter array ends and then the rest of the values are added at the end. (i wasn't sure if you wanted us to chop off the rest of it or not)
			newArray[index]=arr1[i];
			index++;
			}
			if(i<arr2.length) {
			newArray[index]=arr2[i];
			index++;
			}
		}
		return newArray;
	}
	
	
//Problem 3.1: Spiral Matrix Generator
	//We have to go top then right then bottom then left then repeat till we have a spiral
	public static int[][] generateSpiral(int n) {
		if (n <= 0) {
            return new int[0][0];
        }
		int[][] matrix = new int [n][n];
		int num =1;
		int top_row = 0;
		int bottom_row = n-1; //the bottom row would be at index n-1
		int left_column=0;
		int right_column= n-1; //the rightmost row would be at index n-1
		while(top_row<=bottom_row && left_column<=right_column) { //This means that the loop will continue as long as there is still unfilled spots in the matrix in the middle of the spiral
			for (int i=left_column; i<=right_column; i++) {//Going across the top row
				matrix[top_row][i]=num++; //starts at 1 and increments till it reaches the last index
			}
			top_row++; //this is how we are moving down a row
			for (int i=top_row; i<=bottom_row; i++) { //Going down rightmost column
				matrix[i][right_column]=num++; //same concept as previous code
			}
			right_column--; //now we have to move left
			if(top_row<=bottom_row) { //Now we are going right to left on that bottom row
				for(int i=right_column; i>= left_column; i--) {
					matrix[bottom_row][i]=num++; //still increasing that number value that will be printed
				}
			bottom_row--; //now we are moving up
			}
			if(left_column<=right_column) { //We are going up the leftmost column
				for(int i=bottom_row; i>=top_row; i--) {
					matrix[i][left_column]=num++; //still incrementing
				}
				left_column++;//incrementing this because we have to move right now
			}
		}
		return matrix;
	}
	
	
	
	//Problem 3.2: Matrix Transpose
	public static int[][] transpose(int[][] matrix){
		if(matrix.length ==0 || matrix ==null) {
			return new int[0][0]; //If the array is empty then that is what we return
		}
		int[][] new_array= new int[matrix.length][matrix.length];
		for(int i=0; i<matrix.length; i++) {
			for(int j=0; j<matrix.length; j++) {
				new_array[j][i]=matrix[i][j];
			}
		}
		return new_array;
	}
	
	
	//Problem 3.3: Island Counter (Challenge)
	public static int countIslands(int[][] grid) {
		if (grid.length ==0 || grid==null) { //gotta make sure the array isnt empty
			return 0;
		}
		int columns= grid[0].length;
		int rows= grid.length;
		int counter=0;
		boolean[][] grid_visited= new boolean[rows][columns]; //we have to keep track of where we have already looked
		
		for(int i=0; i<rows; i++) {
			for(int j=0; j<columns; j++) {
				if(grid[i][j]==1 && !grid_visited[i][j]) { //if we havent visited at that spot then we search at that island using the helper method!
					search_Island(grid, grid_visited, i, j);
					counter++;
					
				}
			}
		}
		return counter;
	}
	
	private static void search_Island(int[][] grid, boolean[][] grid_visited, int i, int j) { //Helper Function for the island counter
		if(grid==null|| grid_visited==null) {
			return;
		}
		int columns= grid[0].length;
		int rows= grid.length;
		if(i<0|| j<0 || i>=rows || j>=columns ||grid_visited[i][j] || grid[i][j]==0) { //base case! This controls when we are searching. It tests if we have gone off the edge
			return;
		}
		grid_visited[i][j]=true; //we don't want to keep testing the same spot
		search_Island(grid, grid_visited, i+1, j); //searches up
		search_Island(grid, grid_visited, i, j+1); //searches right
		search_Island(grid, grid_visited, i-1, j); //searches down
		search_Island(grid, grid_visited, i, j-1); //searches left
	}

	
    public static void main(String[] args) {
    	
    	System.out.println("Problem 1.1: Linear Search With Position Tracking");
    	int[] TestArray = {5,2,8,2,9,2,1,7,2};
        int[] numOfOccurrences = findAllOccurrences(TestArray, 2);
        for(int i=0; i<numOfOccurrences.length; i++) {
        	System.out.print(numOfOccurrences[i]);
        	if(i<numOfOccurrences.length -1) {
        		System.out.print(", ");
        	}
        }      
        System.out.println();
    	System.out.println("Expected: 1, 3, 5, 8");
        
    	
    	
    	System.out.println();
    	System.out.println("Problem 1.2: Array Equality Checker");
        int[] TestArray1 = {1,2,3,4,5};
        int[] TestArray2= {1,2,3,4,5};
        System.out.println("Test Array 1:{1,2,3,4,5} and Test Array 2:{1,2,3,4,5}");
        System.out.println(arraysEqual(TestArray1, TestArray2));
        System.out.println("Expected: true");
        int[] TestArray3 = {1,3,4,7};
        int[] TestArray4 = {1,2,4};
        System.out.println("Test Array 3:{1,3,4,7} and Test Array 4:{1,2,4}");
        System.out.println(arraysEqual(TestArray3, TestArray4));
        System.out.println("Expected: false");
        int[] TestArray5= {2,4,6,8};
        int[] TestArray6= {2,3,6,8};
        System.out.println("Test Array 5:{2,4,6,8} and Test Array 6:{2,3,6,8}");
        System.out.println(arraysEqual(TestArray5, TestArray6));
        System.out.println("Expected: false");

        
        
        
        System.out.println();
        System.out.println("Problem 1.3: Subsequence Finder");
        int[] Problem1_3_TestArray1= {1,2,3,4,5};
        int[] Problem1_3_TestArray2= {1,3,5};
        int[] Problem1_3_TestArray3= {1,5,3};
        System.out.println("Example 1: main array: {1,2,3,4,5} and sub array: {1,3,5}");
        System.out.println(isSubsequence(Problem1_3_TestArray1, Problem1_3_TestArray2));
        System.out.println("Expected: true");
        System.out.println("Example 2: main array: {1,2,3,4,5} and sub array: {1,5,3}");
        System.out.println(isSubsequence(Problem1_3_TestArray1, Problem1_3_TestArray3));
        System.out.println("Expected: false");

        
        
        
        System.out.println();
        System.out.println("Problem 2.1: Merge Sorted Arrays");
        int[] Problem2_1_TestArray1= {1,3,5,4};
        int[] Problem2_1_TestArray2= {2,6,7};
        int[] TestedMerge = mergeSorted(Problem2_1_TestArray1, Problem2_1_TestArray2);
        for(int i=0; i<TestedMerge.length; i++) {
        	System.out.print(TestedMerge[i]);
        	if(i<TestedMerge.length-1) {
        		System.out.print(", ");
        	}
        }
        System.out.println();
        System.out.println("Expected: 1, 2, 3, 4, 5, 6, 7");
        
        
        
        System.out.println();
        System.out.println("Problem 2.2: Array Partitioning");
        int [] Problem2_2_TestArray = {7,2,9,1,5,3,8,4};
        System.out.println("Test Array: 7,2,9,1,5,3,8,4");
        int []TestedPartitionArray= partitionArray(Problem2_2_TestArray, 5);
        for(int i=0; i<TestedPartitionArray.length; i++) {
        	System.out.print(TestedPartitionArray[i]);
        	if(i<TestedPartitionArray.length-1) {
        		System.out.print(", ");
        	}
        }
        System.out.println();
        System.out.println("Expected: 2, 1, 3, 4, 5, 7, 9, 8. However, the exact arrangment does not matter as long as the partitioning is correct!");
        
        
        
        System.out.println();
        System.out.println("Problem 2.3: Interleave Arrays");
        int[] Problem2_3_TestArray1 = {1,2,3};
        int[] Problem2_3_TestArray2 = {4,5,6};
        System.out.println("Test Array 1:{1,2,3} and Test Array 2:{4,5,6}");
        int[] TestedInterleave = interleave(Problem2_3_TestArray1, Problem2_3_TestArray2);
        for(int i=0; i<TestedInterleave.length; i++) {
        	System.out.print(TestedInterleave[i]);
        	if(i<TestedInterleave.length-1) {
        		System.out.print(", ");
        	}
        }
        System.out.println();
        System.out.println("Expected: 1,4,2,5,3,6");
        
        
        System.out.println();
        System.out.println("Problem 3.1: Spiral Matrix Generator");
        System.out.println("Example n=3");
        int[][] TestedSpiralMatrix = generateSpiral(3);
        for(int i=0; i<TestedSpiralMatrix.length; i++) {
        	for(int j=0; j<TestedSpiralMatrix.length; j++) {
        		System.out.print(TestedSpiralMatrix[i][j]+" ");
        	}
        	System.out.println();
        }
        System.out.println();
        System.out.println("Expected: \n1 2 3 \n8 9 4 \n7 6 5");
        
        
      
        
        System.out.println();
        System.out.println("Problem 3.2: Matrix Transpose");
        int[][] TestMatrix = {
        		{1,2,3,4},
        		{5,6,7,8},
        		{9,10,11,12},
        		{13,14,15,16}};
    	System.out.println("Example Matrix:");
    	for(int i=0; i<TestMatrix.length; i++) {
        	for(int j=0; j<TestMatrix.length; j++) {
        		System.out.print(TestMatrix[i][j]+" ");
        	}
        	System.out.println();
        }
    	System.out.println();
        System.out.println("Transposed Matrix:");
        int[][] TestedMatrixTranspose = transpose(TestMatrix);
        for(int i=0; i<TestedMatrixTranspose.length; i++) {
        	for(int j=0; j<TestedMatrixTranspose.length; j++) {
        		System.out.print(TestedMatrixTranspose[i][j]+" ");
        	}
        	System.out.println();
        }
        System.out.println();
        System.out.println("Expected: \n1 5 9 13 \n2 6 10 14 \n3 7 11 15 \n44 8 12 16");
        
       
        
       
        System.out.println();
        System.out.println("Problem 3.3: Island Counter");
            int[][] grid = {
                {1, 1, 0, 0, 0},
                {1, 0, 0, 1, 1},
                {0, 0, 0, 0, 0},
                {0, 0, 1, 1, 0}};
        System.out.println("Example Grid:");
        	for (int i = 0; i < grid.length; i++) {          
                for (int j = 0; j < grid[i].length; j++) { 
                    System.out.print(grid[i][j] + " "); 
                }
                System.out.println(); 
        	}
         int num_of_islands = countIslands(grid);
         System.out.println("\nNumber of islands in the grid: " + num_of_islands);
        
        
        
        
    }
}
