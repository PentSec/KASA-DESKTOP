package com.mchange.v1.util;

/* JADX INFO: loaded from: classes2.dex */
public class BrokenObjectException extends Exception {
    Object broken;

    public BrokenObjectException(Object obj, String str) {
        super(str);
        this.broken = obj;
    }

    public Object getBrokenObject() {
        return this.broken;
    }

    public BrokenObjectException(Object obj) {
        this.broken = obj;
    }
}
