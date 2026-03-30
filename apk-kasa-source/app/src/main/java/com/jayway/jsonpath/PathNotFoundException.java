package com.jayway.jsonpath;

/* JADX INFO: loaded from: classes2.dex */
public class PathNotFoundException extends InvalidPathException {
    public PathNotFoundException() {
    }

    public PathNotFoundException(String str) {
        super(str);
    }

    public PathNotFoundException(String str, Throwable th2) {
        super(str, th2);
    }

    public PathNotFoundException(Throwable th2) {
        super(th2);
    }
}
