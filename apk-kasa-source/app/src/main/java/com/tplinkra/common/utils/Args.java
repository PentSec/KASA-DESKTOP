package com.tplinkra.common.utils;

/* JADX INFO: loaded from: classes7.dex */
public class Args {
    public static <T> T a(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new IllegalArgumentException(str + " may not be null");
    }
}
