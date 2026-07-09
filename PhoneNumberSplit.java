/*split phone number */

public class PhoneNumberSplit {
    public static void main(String[] args) {

        long number = 9876543210L;

        String phone = String.valueOf(number);

        System.out.println(
                phone.substring(0, 3) + "-" +
                phone.substring(3, 6) + "-" +
                phone.substring(6, 10)
        );
    }
}