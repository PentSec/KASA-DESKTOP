package com.mchange.v1.util;

import java.util.StringTokenizer;

/* JADX INFO: compiled from: StringTokenizerUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static String[] a(String str, String str2) {
        return b(str, str2, false);
    }

    public static String[] b(String str, String str2, boolean z11) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2, z11);
        String[] strArr = new String[stringTokenizer.countTokens()];
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            strArr[i11] = stringTokenizer.nextToken();
            i11++;
        }
        return strArr;
    }
}
