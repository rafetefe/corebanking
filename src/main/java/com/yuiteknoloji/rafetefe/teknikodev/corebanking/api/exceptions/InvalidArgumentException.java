package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions;

import java.util.Objects;

public class InvalidArgumentException extends FormattedExceptionBase {
    public InvalidArgumentException() {
    }

    public InvalidArgumentException(String message) {
        super(message);
    }

    public InvalidArgumentException(String format, Object arg1) {
        super(format, arg1);
    }

    public InvalidArgumentException(String format, Object arg1, Object arg2) {
        super(format, arg1, arg2);
    }
}
