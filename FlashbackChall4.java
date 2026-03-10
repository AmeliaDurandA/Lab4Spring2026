import java.util.Scanner;
/**
* This java app will print a diamond of stars, which can now be edited by the
* user to alter the diamond's max width. If the width is even, the java app 
* will automatically add 1 to make the width odd.
*
* @author Amelia Durand, adurandamador@student.sdccd.edu
* @since 3/9/2026 (Amelia Durand, v1.0)
* @version v1.0
*/
public class FlashbackChall4
{
    public static void main(String args[]) {

        //// vars section
        int width;     // largest width of stars
        int line;      // current line number
        int spaces;    // number of spaces before stars
        int stars;     // number of stars to print
        Scanner keyboard = new Scanner(System.in);

        // prompt user
        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();

        // ensure width is odd
        if(width % 2 == 0) {
            width += 1;
        }

        //// top half section
        // number of lines in top half = (width / 2) + 1
        for(line = 1, spaces = width / 2; line <= (width / 2) + 1; line++, spaces--) {

            // print spaces
            for(int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }

            // print stars
            for(stars = 1; stars <= (line * 2 - 1); stars++) {
                System.out.print("*");
            }

            System.out.println(""); // move to next line
        }

        //// bottom half
        // start from one less than to  half's largest line
        for(line = (width / 2); line > 0; line--, spaces++) {

            // print spaces
            for(int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }

            // print stars
            for(stars = 1; stars <= (line * 2 - 1); stars++) {
                System.out.print("*");
            }

            System.out.println(""); // move to next line
        }

    } //// end main()
} //// end class