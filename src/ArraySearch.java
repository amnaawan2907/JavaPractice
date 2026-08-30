import java.util.Scanner;
public class ArraySearch {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        
        System.out.println ("How many numbers do you want to enter?");
        int n = sc.nextInt();
        int[] numbers = new int [n];
        
        for (int i = 0; i< numbers.length; i++){
            System.out.print("Enter number " + (i+1) + ": ");
            numbers[i] = sc.nextInt();
        }
        System.out.print("Enter number to search: ");
        int search = sc.nextInt();
        sc.close();           
    
    boolean found = false;
    for (int i=0; i<numbers.length; i++){
     if (numbers[i] == search){
         System.out.println(search + " was found at index " + i);
    found = true;
      break; 
 }
 }
    if (!found) {
    System.out.println(search + " was not found.");
}
    }
}
    

