package h6;

import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SystemUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f77044a = Pattern.compile("(?<!\\$)\\$\\{\\s*(.+?)\\s*\\}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f77045b = Pattern.compile("\\$\\$\\{\\s*(.+?)\\s*\\}");

    private static String a(String str, Map<String, String> map) {
        Matcher matcher = f77044a.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String str2 = map.get(matcher.group(1));
            if (str2 != null) {
                matcher.appendReplacement(stringBuffer, str2);
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static String b(String str) {
        Matcher matcher = f77045b.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, '\\' + matcher.group(0).substring(1));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static String c(String str) {
        return d(str, System.getenv());
    }

    public static String d(String str, Map<String, String> map) {
        return b(a(str, map));
    }

    private static Map<String, String> e() {
        return Collections.checkedMap(System.getProperties(), String.class, String.class);
    }

    public static String f(String str) {
        return c(a(str, e()));
    }
}
