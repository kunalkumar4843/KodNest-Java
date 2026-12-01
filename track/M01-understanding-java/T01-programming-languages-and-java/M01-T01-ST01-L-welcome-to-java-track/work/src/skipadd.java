public class skipadd {

    public static void main(String[] args) {
        int total = 0;

        int number = 1;
        while (number <= 5) {
            if (number == 3) {
                number++;
                continue;
            }

            System.out.println(number);
            total += number;
            number++;
        }

        System.out.println(total);

    }
}
