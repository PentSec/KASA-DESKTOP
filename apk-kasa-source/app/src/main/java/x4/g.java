package x4;

import com.jayway.jsonpath.JsonPathException;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static String a(CharSequence... charSequenceArr) {
        if (charSequenceArr.length == 0) {
            return "";
        }
        if (charSequenceArr.length == 1) {
            return charSequenceArr[0].toString();
        }
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < charSequenceArr.length; i13++) {
            int length = charSequenceArr[i13].length();
            i12 += length;
            if (i11 != -2 && length > 0) {
                i11 = i11 == -1 ? i13 : -2;
            }
        }
        if (i12 == 0) {
            return "";
        }
        if (i11 > 0) {
            return charSequenceArr[i11].toString();
        }
        StringBuilder sb2 = new StringBuilder(i12);
        for (CharSequence charSequence : charSequenceArr) {
            sb2.append(charSequence);
        }
        return sb2.toString();
    }

    public static String b(String str, boolean z11) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringWriter stringWriter = new StringWriter(length * 2);
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt > 4095) {
                stringWriter.write("\\u" + c(cCharAt));
            } else if (cCharAt > 255) {
                stringWriter.write("\\u0" + c(cCharAt));
            } else if (cCharAt > 127) {
                stringWriter.write("\\u00" + c(cCharAt));
            } else if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        stringWriter.write(92);
                        stringWriter.write(98);
                        break;
                    case '\t':
                        stringWriter.write(92);
                        stringWriter.write(116);
                        break;
                    case '\n':
                        stringWriter.write(92);
                        stringWriter.write(110);
                        break;
                    case 11:
                    default:
                        if (cCharAt > 15) {
                            stringWriter.write("\\u00" + c(cCharAt));
                        } else {
                            stringWriter.write("\\u000" + c(cCharAt));
                        }
                        break;
                    case '\f':
                        stringWriter.write(92);
                        stringWriter.write(102);
                        break;
                    case '\r':
                        stringWriter.write(92);
                        stringWriter.write(114);
                        break;
                }
            } else if (cCharAt == '\"') {
                stringWriter.write(92);
                stringWriter.write(34);
            } else if (cCharAt == '\'') {
                if (z11) {
                    stringWriter.write(92);
                }
                stringWriter.write(39);
            } else if (cCharAt == '/') {
                stringWriter.write(92);
                stringWriter.write(47);
            } else if (cCharAt != '\\') {
                stringWriter.write(cCharAt);
            } else {
                stringWriter.write(92);
                stringWriter.write(92);
            }
        }
        return stringWriter.toString();
    }

    public static String c(char c11) {
        return Integer.toHexString(c11).toUpperCase();
    }

    public static String d(String str, Iterable<? extends Object> iterable) {
        return e(str, "", iterable);
    }

    public static String e(String str, String str2, Iterable<? extends Object> iterable) {
        Iterator<? extends Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(it.next());
        sb2.append(str2);
        while (it.hasNext()) {
            sb2.append(str);
            sb2.append(str2);
            sb2.append(it.next());
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public static <T extends CharSequence> T f(T t11, String str, Object... objArr) {
        if (t11 == null) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
        if (t11.length() != 0) {
            return t11;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static <T> T g(T t11, String str, Object... objArr) {
        if (t11 != null) {
            return t11;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringWriter stringWriter = new StringWriter(length);
        StringBuffer stringBuffer = new StringBuffer(4);
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (z12) {
                stringBuffer.append(cCharAt);
                if (stringBuffer.length() == 4) {
                    try {
                        stringWriter.write((char) Integer.parseInt(stringBuffer.toString(), 16));
                        stringBuffer.setLength(0);
                        z11 = false;
                        z12 = false;
                    } catch (NumberFormatException e11) {
                        throw new JsonPathException("Unable to parse unicode value: " + ((Object) stringBuffer), e11);
                    }
                } else {
                    continue;
                }
            } else if (z11) {
                if (cCharAt == '\"') {
                    stringWriter.write(34);
                } else if (cCharAt == '\'') {
                    stringWriter.write(39);
                } else if (cCharAt == '\\') {
                    stringWriter.write(92);
                } else if (cCharAt == 'b') {
                    stringWriter.write(8);
                } else if (cCharAt == 'f') {
                    stringWriter.write(12);
                } else if (cCharAt == 'n') {
                    stringWriter.write(10);
                } else if (cCharAt == 'r') {
                    stringWriter.write(13);
                } else if (cCharAt == 't') {
                    stringWriter.write(9);
                } else if (cCharAt != 'u') {
                    stringWriter.write(cCharAt);
                } else {
                    z11 = false;
                    z12 = true;
                }
                z11 = false;
            } else if (cCharAt == '\\') {
                z11 = true;
            } else {
                stringWriter.write(cCharAt);
            }
        }
        if (z11) {
            stringWriter.write(92);
        }
        return stringWriter.toString();
    }
}
