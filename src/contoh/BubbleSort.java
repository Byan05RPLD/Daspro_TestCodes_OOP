package contoh;

public class BubbleSort {
    public int[] bubbleSort(int[] arr, int iteration) {
       
        if (iteration <= 0) {
            return arr;
        }

        int n = arr.length;
      
        int maxIteration = n - 1;

        int loopCount = Math.min(iteration, maxIteration);

        for (int i = 0; i < loopCount; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }
}
