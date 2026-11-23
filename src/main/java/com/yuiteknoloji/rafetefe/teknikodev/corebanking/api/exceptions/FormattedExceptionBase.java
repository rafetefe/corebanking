package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions;

import org.slf4j.helpers.MessageFormatter;

import java.text.Format;
import java.util.Objects;

public abstract class FormattedExceptionBase extends RuntimeException{
    public FormattedExceptionBase(){}
    public FormattedExceptionBase(String message){super(message);}
    public FormattedExceptionBase(String format, Object arg1){
        super(MessageFormatter.format(format, arg1).getMessage());
    }
    public FormattedExceptionBase(String format, Object arg1, Object arg2){
        super(MessageFormatter.format(format, arg1, arg2).getMessage());
    }
}
