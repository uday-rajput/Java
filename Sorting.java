// 1)bubble sort

public class Sorting {
    public static void printArray(int arr[]){
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]+"");
        }
        System.out.println();
    }
    public static void main(String[] args){
       int[] arr = {5,-2,6,7,2,0,7,2};
       int n = arr.length ;
       //outerloop 
       for(int i=0;i<n-1;i++){
        //innerloop
        for(int j=0;j<n-1;j++){

            if(arr[j]>arr[j+1]){
          //swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

            }
          } 
       }
       printArray(arr);
  }    
}

// 2) selection sort 

class Sorting{

 public static void printArray(int arr[]){
    for(int i=0 ; i<arr.length; i++){
        System.out.print(arr[i] +" ");
    }
    System.out.println();
  }

  public static void main(String args[]){
    int arr[] ={7, 8, 1, 3, 2};
    
    //selection sort 
    for(int i=0; i<arr.length; i++){
           int smallest = i ;
        for(int j=i+1; j<arr.length; j++){

           if(arr[j] < arr[smallest]){
            smallest = j;
           }
        }
        //swap
        int temp = arr[smallest];
        arr[smallest] = arr[i];
        arr[i] = temp;
    }    
    printArray(arr);
  
}
}

3) insertion sort ?

