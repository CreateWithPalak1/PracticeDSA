public class CapitalizeWords{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String result = "";

        String[] words = input.split(" ");

        for (String word : words) {
            if (!word.isEmpty()) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
            }
        }

        result = result.substring(0, result.length() - 1);

        System.out.println(result);
        scanner.close();
    }
}

