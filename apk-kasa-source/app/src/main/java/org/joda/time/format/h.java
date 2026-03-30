package org.joda.time.format;

import androidx.work.WorkRequest;
import io.netty.util.internal.StringUtil;
import java.io.IOException;

/* JADX INFO: compiled from: FormatUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f85693a = Math.log(10.0d);

    public static void a(Appendable appendable, int i11, int i12) throws IOException {
        if (i11 < 0) {
            appendable.append('-');
            if (i11 == Integer.MIN_VALUE) {
                while (i12 > 10) {
                    appendable.append('0');
                    i12--;
                }
                appendable.append("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            while (i12 > 1) {
                appendable.append('0');
                i12--;
            }
            appendable.append((char) (i11 + 48));
            return;
        }
        if (i11 >= 100) {
            int iLog = i11 < 1000 ? 3 : i11 < 10000 ? 4 : ((int) (Math.log(i11) / f85693a)) + 1;
            while (i12 > iLog) {
                appendable.append('0');
                i12--;
            }
            appendable.append(Integer.toString(i11));
            return;
        }
        while (i12 > 2) {
            appendable.append('0');
            i12--;
        }
        int i13 = ((i11 + 1) * 13421772) >> 27;
        appendable.append((char) (i13 + 48));
        appendable.append((char) (((i11 - (i13 << 3)) - (i13 << 1)) + 48));
    }

    public static void b(StringBuffer stringBuffer, int i11, int i12) {
        try {
            a(stringBuffer, i11, i12);
        } catch (IOException unused) {
        }
    }

    public static void c(Appendable appendable, int i11) throws IOException {
        if (i11 < 0) {
            appendable.append('-');
            if (i11 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            appendable.append((char) (i11 + 48));
        } else {
            if (i11 >= 100) {
                appendable.append(Integer.toString(i11));
                return;
            }
            int i12 = ((i11 + 1) * 13421772) >> 27;
            appendable.append((char) (i12 + 48));
            appendable.append((char) (((i11 - (i12 << 3)) - (i12 << 1)) + 48));
        }
    }

    public static void d(Appendable appendable, long j11) throws IOException {
        int i11 = (int) j11;
        if (i11 == j11) {
            c(appendable, i11);
        } else {
            appendable.append(Long.toString(j11));
        }
    }

    public static void e(StringBuffer stringBuffer, int i11) {
        try {
            c(stringBuffer, i11);
        } catch (IOException unused) {
        }
    }

    public static void f(StringBuffer stringBuffer, long j11) {
        try {
            d(stringBuffer, j11);
        } catch (IOException unused) {
        }
    }

    public static int g(long j11) {
        if (j11 < 0) {
            if (j11 != Long.MIN_VALUE) {
                return g(-j11) + 1;
            }
            return 20;
        }
        if (j11 < 10) {
            return 1;
        }
        if (j11 < 100) {
            return 2;
        }
        if (j11 < 1000) {
            return 3;
        }
        if (j11 < WorkRequest.MIN_BACKOFF_MILLIS) {
            return 4;
        }
        return 1 + ((int) (Math.log(j11) / f85693a));
    }

    static String h(String str, int i11) {
        int i12 = i11 + 32;
        String strConcat = str.length() <= i12 + 3 ? str : str.substring(0, i12).concat("...");
        if (i11 <= 0) {
            return "Invalid format: \"" + strConcat + StringUtil.DOUBLE_QUOTE;
        }
        if (i11 >= str.length()) {
            return "Invalid format: \"" + strConcat + "\" is too short";
        }
        return "Invalid format: \"" + strConcat + "\" is malformed at \"" + strConcat.substring(i11) + StringUtil.DOUBLE_QUOTE;
    }

    static int i(CharSequence charSequence, int i11) {
        int iCharAt = charSequence.charAt(i11) - '0';
        return (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i11 + 1)) - 48;
    }
}
