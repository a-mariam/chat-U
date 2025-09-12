package com.example.chatUp.exceptions;

public class ChatUException extends Throwable{
    public ChatUException(String message) {
        super(message);
    }

    public ChatUException(String message, Throwable cause) {
        super(message, cause);
    }

    public ChatUException(Throwable cause) {
        super(cause);
    }
}
