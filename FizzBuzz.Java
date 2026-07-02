public class FizzBuzz {

    public static String checkNumber(int number) {
         if (number % 3 == 0 && number % 5 == 0) {
             return "FizzBuzz";
         } else if (number % 3 == 0) {
             return "Fizz"; 
         } else if (number % 5 == 0) {
             return "Buzz";
         } else {
             return String.valueOf(number);
         }
    }
    public static void main(String[] args) {
        for (int i = 1; 1 <= 100; 1++) {
            System.out.println(checkNumber(i));
        }
    }
}
