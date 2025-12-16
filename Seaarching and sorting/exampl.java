
    import java.util.Arrays;
    public class exampl {
   public static void selectionSort(int[] arr) {
        for(int i=1;i<arr.length;i++){
            int min_idx=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]< arr[min_idx]){
                    min_idx=j;
                }
            }
            if (min_idx != i) {
                int temp = arr[min_idx];
                arr[min_idx] = arr[i];
                arr[i] = temp;

            }
        }
    }
        public static void main(String[]args){
            int arr[]={4,1,3,9,7};
            selectionSort(arr);
            System.out.println("sorted array is");
            System.out.println(Arrays.toString(arr));
            
        }
    
}
}
