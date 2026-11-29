public class ShellSort3 extends SortingAlgorithm2 {


     
     public ShellSort3( int[] arrInput, int n) {
		super( arrInput, n ); 
	}

     @Override
	public void sort() {
          // Increment sequence
          for (int space = n/2; space > 0; space /= 2) {
               for (int i = space; i < n; i++) {
                    int curr = arr[i];
                    int position = i;
               
                    while (position >= space && curr < arr[position - space]) {
                         arr[position] = arr[position - space];
                         position -= space;
                    }
                    arr[position] = curr;
               }
          }
	}
}