package com.mchange.io;

import java.io.InvalidClassException;

/* JADX INFO: loaded from: classes2.dex */
public class UnknownStreamClassException extends InvalidClassException {
    public UnknownStreamClassException(ClassNotFoundException classNotFoundException) {
        super(classNotFoundException.getMessage());
    }
}
