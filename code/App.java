package code;


public class App {
    public static void main(String[] args) {
        System.out.println("== Генерация паролей ==");
        System.out.println("буквы и цифры:    " + PasswordGenerator.generatePassword(12, 123L));
        System.out.println("со спецсимволами: " + PasswordGenerator.generatePassword(16, 7L, true, true, true));

        System.out.println();
        System.out.println("== Проверка надёжности ==");
        System.out.println("abc        -> " + PasswordGenerator.checkPassword("abc"));
        System.out.println("abcdef1234 -> " + PasswordGenerator.checkPassword("abcdef1234"));
        System.out.println("Abcdef123! -> " + PasswordGenerator.checkPassword("Abcdef123!"));

        System.out.println(PasswordGenerator.checkPassword("abc"));
        System.out.println(PasswordGenerator.checkPassword("abcdefgh"));
        System.out.println(PasswordGenerator.checkPassword("abcdef1234"));
        System.out.println(PasswordGenerator.checkPassword("Abcdef1234"));
        System.out.println(PasswordGenerator.checkPassword("Abcdef123!"));

        PasswordGenerator.checkPassword(PasswordGenerator.generatePassword(12, 123L));                                   // => "Надёжный пароль (оценка 4 из 5)"
        PasswordGenerator.checkPassword(PasswordGenerator.generatePassword(12, 123L, true, true, true));                 // => "Очень надёжный пароль (оценка 5 из 5)"
        PasswordGenerator.checkPassword(PasswordGenerator.generatePassword(8, 1L, false, false, false));
    }
}