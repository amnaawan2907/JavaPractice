import java.util.Scanner;
public class StringPractice {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();
        name = name.trim();
        System.out.println("Hello! "+ name);
        System.out.println("Number of characters: " + name.replace(" ","").length()); //chracters in user input name
           System.out.println("First character: " + name.charAt(0));
           System.out.println("Last character: " + name.charAt(name.length()-1));
           System.out.println("Name in uppercase: " + name.toUpperCase() );
           System.out.println("Name in lowercase: " + name.toLowerCase());
        sc.close();
    }     
       }

