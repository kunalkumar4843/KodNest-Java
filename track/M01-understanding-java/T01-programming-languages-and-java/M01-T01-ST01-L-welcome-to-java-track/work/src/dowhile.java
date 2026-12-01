public class dowhile {
    public static void main(String[] args) {
        int total = 0;

        int number = 1;
        do {
            if (number == 3) {
                number++;
                continue;
            }

            System.out.println(number);
            total += number;
            number++;

        } while (number <= 5);

        System.out.println(total);
    }
}