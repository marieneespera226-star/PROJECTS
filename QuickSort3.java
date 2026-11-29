public class QuickSort3 extends SortingAlgorithm2 {

    public QuickSort3(int[] arrInput, int n) {
        super(arrInput, n);
    }

    @Override
    public void sort() {
        quickSort(0, n - 1);
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            
            int pi = partition(low, high);

        
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        int pivot = arr[high]; 
        int i = low - 1;      

        for (int j = low; j < high; j++) {
   
            if (arr[j] <= pivot) {
                i++;

           
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

       
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
