/**
 * OOPSBannerApp
 * Use Case 5: Print OOPS banner using array initialization with String.join()
 *
 * @author Shubham
 * @version 5.0
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        // Array declaration + initialization together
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
