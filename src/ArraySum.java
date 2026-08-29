
public class ArraySum {
    public static void main (String[] args){
  
      
      int[] numbers = {12, 45, 7, 89, 23};
      double sum = 0;
      double avg = 0;
      int smallest = numbers[0];
      int largest = numbers [0];
      
      for (int i=0; i<numbers.length; i++){
      System.out.println(numbers[i]);
      
      sum += numbers[i];
      avg = sum/numbers.length;
      }
        System.out.println ("Sum: " + sum );
        System.out.println ("Average: " + avg );  
        
 for (int i=0; i<numbers.length; i++){
     if (numbers[i]< smallest){
         smallest = numbers [i];
     }
     if (numbers[i]> largest){
         largest = numbers [i];
     }
 }
     System.out.println ( "Smallest: " + smallest );
      System.out.println ( "Largest: " + largest );
 }
}
