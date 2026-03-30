package com.mchange.v1.lang;

/* JADX INFO: loaded from: classes2.dex */
public class AmbiguousClassNameException extends Exception {
    AmbiguousClassNameException(String str, Class cls, Class cls2) {
        super(str + " could refer either to " + cls.getName() + " or " + cls2.getName());
    }
}
