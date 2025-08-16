1. Print all elements of a 2D array
public class PrintElements {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}

2. Find the sum of all elements
public class SumElements {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum += arr[i][j];
            }
        }
        System.out.println("Sum: " + sum);
    }
}

3. Find the average of array elements
public class AverageElements {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int sum = 0, count = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum += arr[i][j];
                count++;
            }
        }
        double avg = (double)sum/count;
        System.out.println("Average: " + avg);
    }
}

4. Find the maximum element
public class MaxElement {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,15,6},{7,8,9}};
        int max = arr[0][0];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>max) max = arr[i][j];
            }
        }
        System.out.println("Maximum: " + max);
    }
}

5. Find the minimum element
public class MinElement {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,0}};
        int min = arr[0][0];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]<min) min = arr[i][j];
            }
        }
        System.out.println("Minimum: " + min);
    }
}