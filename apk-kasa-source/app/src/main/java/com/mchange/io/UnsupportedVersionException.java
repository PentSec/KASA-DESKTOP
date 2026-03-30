package com.mchange.io;

import java.io.InvalidClassException;

/* JADX INFO: loaded from: classes2.dex */
public class UnsupportedVersionException extends InvalidClassException {
    public UnsupportedVersionException(String str) {
        super(str);
    }

    public UnsupportedVersionException(Object obj, int i11) {
        this(obj.getClass().getName() + " -- unsupported version: " + i11);
    }
}
