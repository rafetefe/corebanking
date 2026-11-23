package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions;

import java.util.Objects;

public class NotFoundException extends FormattedExceptionBase{

    public NotFoundException() {
    }

    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String format, Object arg1) {
        super(format, arg1);
    }

    public NotFoundException(String format, Object arg1, Object arg2) {
        super(format, arg1, arg2);
    }
}
