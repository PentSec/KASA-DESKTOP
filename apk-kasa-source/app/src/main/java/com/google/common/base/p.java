package com.google.common.base;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Strings.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static String a(String string) {
        return k.a(string);
    }

    public static boolean b(String string) {
        return k.d(string);
    }

    public static String c(String template, Object... args) {
        int iIndexOf;
        String strValueOf = String.valueOf(template);
        int i11 = 0;
        if (args == null) {
            args = new Object[]{"(Object[])null"};
        } else {
            for (int i12 = 0; i12 < args.length; i12++) {
                args[i12] = d(args[i12]);
            }
        }
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + (args.length * 16));
        int i13 = 0;
        while (i11 < args.length && (iIndexOf = strValueOf.indexOf("%s", i13)) != -1) {
            sb2.append((CharSequence) strValueOf, i13, iIndexOf);
            sb2.append(args[i11]);
            i13 = iIndexOf + 2;
            i11++;
        }
        sb2.append((CharSequence) strValueOf, i13, strValueOf.length());
        if (i11 < args.length) {
            sb2.append(" [");
            sb2.append(args[i11]);
            for (int i14 = i11 + 1; i14 < args.length; i14++) {
                sb2.append(", ");
                sb2.append(args[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    private static String d(Object o11) {
        if (o11 == null) {
            return "null";
        }
        try {
            return o11.toString();
        } catch (Exception e11) {
            String str = o11.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(o11));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e11);
            return SimpleComparison.LESS_THAN_OPERATION + str + " threw " + e11.getClass().getName() + SimpleComparison.GREATER_THAN_OPERATION;
        }
    }
}
