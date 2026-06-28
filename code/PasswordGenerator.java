package code;

public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*";

     public static String generatePassword(int length,long seed){
        return generatePassword(length, seed, true, true, false);
     }

    public static String generatePassword(int length,long seed, boolean useUppercase, boolean useDigits, boolean useSpecial){
        var alphabetStr = LOWERCASE;
        if(useUppercase){
            alphabetStr+=UPPERCASE;
        }
        if(useDigits){
            alphabetStr+=DIGITS;
        }
        if(useSpecial){
            alphabetStr+=SPECIAL;
        }
        var alphabet = alphabetStr.toCharArray();
        StringBuilder result = new StringBuilder();

        if (length <= 0) {
           return result.toString();
        }
        
        if(seed < 0){
            seed = Math.abs(seed);
        }    
        if(seed == 0){
            seed = 1;
        }

        var current = seed;
        for (int i = 0; i < length; i++) {
            current = nextRandom(current);
            int index = (int) (current % alphabet.length);
            result.append(alphabet[index]);
        }
        return result.toString();
    }

    private static long nextRandom(long number) {
        return (16807L * number) % 2147483647L;
    }

      public static String checkPassword(String password) {
        int score = 0;

        boolean hasLowercase = false;
        boolean hasUppercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        if (password.length() >= 8) {
            score++;
        }

        for (char c : password.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                hasLowercase = true;
            }

            if (c >= 'A' && c <= 'Z') {
                hasUppercase = true;
            }

            if (c >= '0' && c <= '9') {
                hasDigit = true;
            }

            if (SPECIAL.indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }

        if (hasLowercase) {
            score++;
        }

        if (hasUppercase) {
            score++;
        }

        if (hasDigit) {
            score++;
        }

        if (hasSpecial) {
            score++;
        }

        String verdict;

        if (score <= 2) {
            verdict = "Слабый";
        } else if (score == 3) {
            verdict = "Средний";
        } else if (score == 4) {
            verdict = "Надёжный";
        } else {
            verdict = "Очень надёжный";
        }

        return verdict + " пароль (оценка " + score + " из 5)";
    }
}