public class HeapSort3 extends SortingAlgorithm2 {

    public HeapSort3(int[] arrInput, int n) {
        super(arrInput, n);
    }

    @Override
    public void sort() {
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(n, i);
        }

        for (int i = n - 1; i > 0; i--) {
     
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

         
            heapify(i, 0);
        }
    }

    private void heapify(int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

 
        if (left < size && arr[left] > arr[largest]) {
            largest = left;
        }

   
        if (right < size && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != root) {
            int swap = arr[root];
            arr[root] = arr[largest];
            arr[largest] = swap;

     
            heapify(size, largest);
        }
    }
}
