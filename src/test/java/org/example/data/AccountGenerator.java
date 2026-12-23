package org.example.data;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

/** Random account data that meets the rules in section 6.1 of the functional document v6. */
public final class AccountGenerator {

    private static final String UPPER = "ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijkmnpqrstuvwxyz";
    private static final String DIGITS = "23456789";
    private static final String SPECIAL = "!@#$%*+";

    private static final int USER_ID_LENGTH = 10;
    private static final int PASSWORD_LENGTH = 12;

    private static final SecureRandom RANDOM = new SecureRandom();

    private AccountGenerator() {
    }

    /** Creates an account that is not in the list of accounts of previous runs. */
    public static Account newAccount(Predicate<Account> alreadyUsed) {
        Account account;
        do {
            String userId = random(USER_ID_LENGTH, UPPER, LOWER, DIGITS);
            String password = random(PASSWORD_LENGTH, UPPER, LOWER, DIGITS, SPECIAL);
            String email = random(USER_ID_LENGTH, LOWER, DIGITS) + "@example.com";
            account = new Account(userId, password, email);
        } while (alreadyUsed.test(account));
        return account;
    }

    /** Uses at least one character of every group. The first one is always from the first group, a letter. */
    private static String random(int length, String... groups) {
        String all = String.join("", groups);
        List<Character> rest = new ArrayList<>();
        for (int i = 1; i < groups.length; i++) {
            rest.add(pick(groups[i]));
        }
        while (rest.size() < length - 1) {
            rest.add(pick(all));
        }
        Collections.shuffle(rest, RANDOM);

        StringBuilder text = new StringBuilder().append(pick(groups[0]));
        rest.forEach(text::append);
        return text.toString();
    }

    private static char pick(String characters) {
        return characters.charAt(RANDOM.nextInt(characters.length()));
    }
}
