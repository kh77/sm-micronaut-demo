package com.sm.exception;

public class UserNotFoundException extends BusinessException {
    public UserNotFoundException(String userId) {
        super("User not found with id: " + userId);
    }
}
