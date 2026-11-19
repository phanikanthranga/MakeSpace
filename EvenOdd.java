public class EvenOdd
{ 
  public static void main(String[] args)
    { 
      //Declare and initialize the array elements 
      int arr[] = { 34, 49, 20, 29, 37, 49, 4, 3892, 349, 301 }; 
      //get the length of the array 
      int len = arr.length; 
      //Logic for even array elements 
      System.out.println("The even numbers are:"); 
      for(int i=0; i<len; i++)
      { 
          if(arr[i]%2==0)
          { 
            System.out.print(arr[i]+" "); 
          } 
      } 

      //Logic for odd array elements 
      System.out.println("The odd numbers are:"); 
      for(int j=0; j<len; j++)
      { 
        if(arr[i]%2==1)
        {  
          System.out.print(arr[i]+" "); 
        } 
      } 
    } 
}
