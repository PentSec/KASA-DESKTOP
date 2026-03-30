package com.mchange.v2.ser;

import java.io.InvalidClassException;

/* JADX INFO: loaded from: classes3.dex */
public class UnsupportedVersionException extends InvalidClassException {
    public UnsupportedVersionException(String str) {
        super(str);
    }

    public UnsupportedVersionException(Object obj, int i11) {
        this(obj.getClass().getName() + " -- unsupported version: " + i11);
    }
}
