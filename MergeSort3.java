public class MergeSort3 extends SortingAlgorithm2 {


        public MergeSort3(int[] arrInput1, int n) {
            super(arrInput1, n);
        }

    
        public void sort() {
            mergeSort(0, n - 1);
        }


        private void mergeSort(int left, int right) {
            if (left < right) {
                int mid = left + (right - left) / 2;

                mergeSort(left, mid);

                mergeSort(mid + 1, right);
                
                merge(left, mid, right);
            }
        }
       private void merge(int left, int mid, int right) {
        int size1 = mid - left + 1;
        int size2 = right - mid;

        
        int[] L = new int[size1];
        int[] R = new int[size2];


        for (int i = 0; i < size1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < size2; j++) {
            R[j] = arr[mid + 1 + j];
        }

       
        int i = 0, j = 0, k = left;
        while (i < size1 && j < size2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

      
        while (i < size1) {
            arr[k] = L[i];
            i++;
            k++;
        }

       
        while (j < size2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}    