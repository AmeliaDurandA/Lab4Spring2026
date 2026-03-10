import java.util.Scanner;
/**
* This java app wil determine whether words have the property where moving
* the first letter to the end and reversing the result produces the original 
* word.
*
* @author Amelia Durand, adurandamador@student.sdccd.edu
* @since 3/9/2026 (Amelia Durand, vi.0)
* @version v1.0
*/

public class ReverseWord {

    public static void main (String[] args){

        //// vars section
        String word, remaining, combined, flipped;
        char firstLetter;
        String answer;
        String line;

        // Create Scanner object to get input
        Scanner keyboard = new Scanner(System.in);

        do{

            System.out.print("Enter words separated by a space ending with the word quit: ");
            line = keyboard.nextLine().toLowerCase();

            // split the line into individual words
            Scanner lineScanner = new Scanner(line);

            word = lineScanner.next();

            //// while loop pit looking for quit
            while(!word.equals("quit")){

                // clear combined and flipped each pass
                combined = "";
                flipped = "";

                // get first letter
                firstLetter = word.charAt(0);

                // get remaining letters
                remaining = word.substring(1);

                // move first letter to the end
                combined = remaining + firstLetter;

                // reverse combined using for loop
                for(int i = combined.length() - 1; i >= 0; i--){
                    flipped += combined.charAt(i);
                }

                // test if flipped equals original word
                if(flipped.equals(word)){
                    System.out.println(word + " works");
                }
                else{
                    System.out.println(word + " does not work");
                }

                // get next word
                word = lineScanner.next();
            }

            // ask user if they want to repeat
            System.out.print("Enter yes to process another line? ");
            answer = keyboard.nextLine();

        }while(answer.equalsIgnoreCase("yes"));

    }//// end main
}//// end class
 