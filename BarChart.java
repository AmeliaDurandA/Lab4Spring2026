import java.util.Random;
/**
* This java app will generate three random integers from 0->999,
* and will assign to integer variables.
*
* @author Amelia Durand, adurandamador@student.sdccd.edu
* @since 3/9/2026 (Amelia Durand, v1.0)
* @version v1.0
*/
public class BarChart {   // Removed _Starter

    public static void main (String[] args) {

        //// vars section
        int first, second, third;

        //// generate and assign random numbers section
        Random generator = new Random();

        first = generator.nextInt(1000);   // 0–999
        second = generator.nextInt(1000);  // 0–999
        third = generator.nextInt(1000);   // 0–999

        //// Print out numbers
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);

        System.out.println(); // blank line

        //// Bar Chart Section
        System.out.println("NUMBER BAR CHART");

        //// first stars
        System.out.print("Number 1: ");
        if (first < 100)
            System.out.print("<100 no stars");
        else
            for (int i = 0; i < first / 100; i++) {
                System.out.print("*");
            }
        System.out.println();

        //// second stars
        System.out.print("Number 2: ");
        if (second < 100)
            System.out.print("<100 no stars");
        else
            for (int i = 0; i < second / 100; i++) {
                System.out.print("*");
            }
        System.out.println();

        //// third stars
        System.out.print("Number 3: ");
        if (third < 100)
            System.out.print("<100 no stars");
        else
            for (int i = 0; i < third / 100; i++) {
                System.out.print("*");
            }
        System.out.println();

    } //// end main()
} //// end class