package org.apache.commons.lang3.time;

import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FastTimeZone.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f84849a = Pattern.compile("^(?:(?i)GMT)?([+-])?(\\d\\d?)?(:?(\\d\\d?))?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TimeZone f84850b = new GmtTimeZone(false, 0, 0);

    public static TimeZone a(String str) {
        if ("Z".equals(str) || "UTC".equals(str)) {
            return f84850b;
        }
        Matcher matcher = f84849a.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        int iB = b(matcher.group(2));
        int iB2 = b(matcher.group(4));
        return (iB == 0 && iB2 == 0) ? f84850b : new GmtTimeZone(c(matcher.group(1)), iB, iB2);
    }

    private static int b(String str) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    private static boolean c(String str) {
        return str != null && str.charAt(0) == '-';
    }
}
