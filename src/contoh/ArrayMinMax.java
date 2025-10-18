package contoh;

public class ArrayMinMax {
     public int[] findMinMax(int[] array) { 
        if (array.length == 0) {
            
return new int[] { Integer.MAX_VALUE, Integer.MIN_VALUE }; 
} 

int min = array[0]; 
int max = array[0]; 

            for (int num : array) { 
                if (num < min) 
                min = num; 
            if (num > max)  
            max = num; 
        } 

            return new int[] { min, max }; 
        } 
    }
