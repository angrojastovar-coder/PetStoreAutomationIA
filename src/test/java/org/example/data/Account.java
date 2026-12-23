package org.example.data;

/** User ID, password and email used by one registration. */
public record Account(String userId, String password, String email) {
}
