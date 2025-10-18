package contoh;

public class SelectionSort {
    public int[] selectionSort(int[] arr, int iteration) {
       
        if (iteration <= 0) {
            return arr;
        }

        int n = arr.length;
       
        int maxIteration = n - 1;
        int loopCount = Math.min(iteration, maxIteration);

        
        for (int i = 0; i < loopCount; i++) {
           
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }

        return arr;
    }
}