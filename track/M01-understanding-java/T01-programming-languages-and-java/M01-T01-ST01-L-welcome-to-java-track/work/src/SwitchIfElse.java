public class SwitchIfElse {
    public static void min(String[] args) {
        int marks = 1;

        switch (marks) {
            case 1:
                System.out.println("Grade A");
            case 2:
            case 3:
            case 4:
                System.out.println("Grade B");
            case 5:
                break;
        }

    }
}
