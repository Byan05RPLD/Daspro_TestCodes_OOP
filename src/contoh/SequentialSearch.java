package contoh;

public class SequentialSearch {
    public int[] sequentialSearch(int[] arr, int target) {
        int index = -1; 
        int iterations = 0;

        for (int i = 0; i < arr.length; i++) {
            iterations++; 
            if (arr[i] == target) {
                index = i; 
                break;    
            }
        }

        return new int[]{index, iterations};
    }
}
