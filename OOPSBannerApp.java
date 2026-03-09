/**
 * OOPSBannerApp
 * Use Case 4: Print OOPS banner using String array and loop
 *
 * @author Shubham
 * @version 4.0
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        // Banner lines stored in array
        String[] banner = {
            String.join(" ", " ***** ", " ***** ", " ***** ", " ****** "),
            String.join(" ", "*     *", "*     *", "*     *", "*     *"),
            String.join(" ", "*     *", "*     *", "*     *", "*     *"),
            String.join(" ", "*     *", " ***** ", " ***** ", " ****** "),
            String.join(" ", "*     *", "*      ", "*      ", "*"),
            String.join(" ", "*     *", "*      ", "*      ", "*"),
            String.join(" ", " ***** ", "*      ", "*      ", "*")
        };

        // Loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}