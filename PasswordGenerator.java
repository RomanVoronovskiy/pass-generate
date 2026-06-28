public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";

    public static String generatePassword(int length) {
        var alphabet = LOWERCASE.toCharArray();
        var result = "";

        if (length <= 0) {
           return result;
        }

        for (int i = 0; i < length; i++) {
            int index = i%alphabet.length;
            result += alphabet[index];
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(generatePassword(5)); // => "abcde"
        System.out.println(generatePassword(30)); // => "abcdefghijklmnopqrstuvwxyzabcd"
        System.out.println(generatePassword(0)); // => ""
    }
}