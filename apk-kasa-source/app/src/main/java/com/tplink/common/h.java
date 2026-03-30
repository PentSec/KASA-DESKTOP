package com.tplink.common;

import java.util.Locale;

/* JADX INFO: compiled from: OSLocaleUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    public static String a() {
        return Locale.getDefault().getCountry();
    }

    public static Locale b() {
        return Locale.getDefault();
    }

    public static String c() {
        return Locale.getDefault().getLanguage();
    }

    public static String d() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    public static String e() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    public static String f() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "_" + locale.getCountry();
    }
}
