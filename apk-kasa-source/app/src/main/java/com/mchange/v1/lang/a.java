package com.mchange.v1.lang;

/* JADX INFO: compiled from: BooleanUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static boolean a(String str) throws IllegalArgumentException {
        if (str.equals("true")) {
            return true;
        }
        if (str.equals("false")) {
            return false;
        }
        throw new IllegalArgumentException("\"str\" is neither \"true\" nor \"false\".");
    }
}
