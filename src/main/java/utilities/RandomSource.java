package utilities;

import com.github.javafaker.Faker;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Random;

public class RandomSource {
    public static String generateRandomPassword() {
        Faker faker = new Faker();
        return faker.internet().password(8, 12, true, true);
    }
    public static String generateRandomMobileNumber() {
        Random random = new Random();
        String[] prefixes = {"010", "011", "012", "015"};
        String prefix = prefixes[random.nextInt(prefixes.length)];

        StringBuilder number = new StringBuilder(prefix);
        for (int i = 0; i < 8; i++) {
            number.append(random.nextInt(10));
        }
        return number.toString();
    }
    public static String generateRandomEmail() {
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        String[] domains = {"@gmail.com", "@outlook.com"};
        String selectedDomain = domains[(int) (Math.random() * domains.length)];
        String randomEmail = RandomStringUtils.random(3, lowerCaseLetters) + RandomStringUtils.random(3, upperCaseLetters) + RandomStringUtils.random(3, digits) + selectedDomain;
        return randomEmail;
    }

    public static String generateRandomName() {
        Faker faker = new Faker();
        return faker.name().firstName();
    }
}